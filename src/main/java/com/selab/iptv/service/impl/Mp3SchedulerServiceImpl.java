package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.Mp3ScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.MP3ScheduleRepository;
import com.selab.iptv.repository.Mp3TerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForMp3ScheduleRepository;
import com.selab.iptv.service.Mp3ScheduleService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class Mp3SchedulerServiceImpl implements Mp3ScheduleService {
    private WebClient apiClient;
    @Value("${addResult.api}")
    private String schedulerAddResultApi;
    private final MP3ScheduleRepository mp3ScheduleRepository;
    private final Mp3TerminalGroupListRepository mp3TerminalGroupListRepository;
    private final TerminalGroupForMp3ScheduleRepository terminalGroupForMp3ScheduleRepository;
    private final TerminalService terminalGroupService;

    public Mp3ScheduleDTO entityToDto(MP3Schedule mp3) {
        return Mp3ScheduleDTO.builder().id(mp3.getId()).mp3Id(mp3.getMp3Id()).startDateEntityData(mp3.getStartDate()).endDateEntityData(mp3.getEndDate())
                .isSucceed(mp3.getIsSucceed()).daysOfWeek(mp3.getDaysOfWeek()).color(mp3.getColor()).description(mp3.getDescription()).name(mp3.getName())
                .registerDate(mp3.getRegisterDate()).build();
    }

    @Override
    public void addSchedule(Mp3ScheduleDTO dto) {
        MP3Schedule schedule = MP3Schedule.builder().name(dto.getName()).description(dto.getDescription()).color(dto.getColor())
                .daysOfWeek(dto.getDaysOfWeek()).endDate(LocalDateTime.parse(dto.getEndDate())).startDate(LocalDateTime.parse(dto.getStartDate()))
                .isSucceed("F").mp3Id(Long.valueOf(dto.getMp3IdList().get(0))).registerDate(LocalDateTime.now()).build();
        Long mp3ScheduleId = mp3ScheduleRepository.save(schedule).getId();

        insertTerminalGroupIdForMp3Schedule(mp3ScheduleId, dto);

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//                .baseUrl(schedulerAddResultApi)
//                .clientConnector(new ReactorClientHttpConnector(client))
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/mp3/add?id="+mp3ScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" MP3 schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("MP3 Schedule api response = ", responseString);

    }

    private void insertTerminalGroupIdForMp3Schedule(Long mp3ScheduleId, Mp3ScheduleDTO dto) {
        for (int i = 0; i < dto.getTerminalGroupIdList().size(); i++) {
            TerminalGroupForMp3Schedule mp3Schedule = new TerminalGroupForMp3Schedule().builder()
                    .groupId(mp3ScheduleId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForMp3ScheduleRepository.save(mp3Schedule);
        }
    }

    @Override
    public Page<Mp3ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return mp3ScheduleRepository.findAll(pageable).map(mp3Schedule -> entityToDto(mp3Schedule));
    }

    @Override
    public boolean isExist(String name) {
        return mp3ScheduleRepository.findByName(name).isPresent();
    }

    @Override
    public Map<String, Object> getFindName(String name) {
        MP3Schedule mp3Schedule = mp3ScheduleRepository.findAllByName(name);
        List<TerminalGroupForMp3Schedule> schedulesTerminal = terminalGroupForMp3ScheduleRepository.findByGroupId(mp3Schedule.getId());
        List<Long> ids = schedulesTerminal.stream()
                .map(TerminalGroupForMp3Schedule::getTerminalGroupId)
                .collect(Collectors.toList());

        List<TerminalGroup> terminalGroupList = terminalGroupService.getTerminalGroupName(ids);
        List<String> names = terminalGroupList.stream()
                .map(TerminalGroup::getName)
                .collect(Collectors.toList());

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("mp3ScheduleDTO", entityToDto(mp3Schedule));
        resultMap.put("terminalGroupName", names);
        return resultMap;
    }

    @Override
    public List<MP3Schedule> getFindAll() {
        return mp3ScheduleRepository.findAll();
    }

    @Override
    public List<MP3Schedule> getFindById(Long mp3Id) {
        return mp3ScheduleRepository.findAllById(mp3Id);
    }

    @Override
    public void deleteByMp3Schedule(Long mp3Id) {
        List<TerminalGroupForMp3Schedule> terminalGroupForMp3Schedules = terminalGroupForMp3ScheduleRepository.findByGroupId(mp3Id);
        for (TerminalGroupForMp3Schedule terminalGroupForMp3Schedule : terminalGroupForMp3Schedules) {
            terminalGroupForMp3ScheduleRepository.deleteById(terminalGroupForMp3Schedule.getId());
        }
        mp3ScheduleRepository.deleteById(mp3Id);
    }

    @Override
    public Page<Mp3ScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable) {
        Page<MP3Schedule> mp3Schedules = mp3ScheduleRepository.findByNameContaining(searchKeyword, pageable);
        return mp3Schedules.map(mp3Schedule -> entityToDto(mp3Schedule));
    }

    @Override
    @Transactional
    public void updateMp3Schedule(String name, Mp3ScheduleDTO dto) {
        MP3Schedule mp3Schedule = mp3ScheduleRepository.findAllByName(name);
        mp3Schedule.setName(dto.getName());
        mp3Schedule.setColor(dto.getColor());
        mp3Schedule.setDescription(dto.getDescription());
        mp3Schedule.setDaysOfWeek(dto.getDaysOfWeek());
        mp3Schedule.setStartDate(LocalDateTime.parse(dto.getStartDate()));
        mp3Schedule.setEndDate(LocalDateTime.parse(dto.getEndDate()));
        mp3ScheduleRepository.save(mp3Schedule);
    }

    @Override
    public List<MP3Schedule> getTerminalGroups(List<Long> terminalGroupId) {
        return Optional.ofNullable(terminalGroupId)
                .filter(ids -> !ids.isEmpty())
                .map(ids -> {
                    List<TerminalGroupForMp3Schedule> mp3Terminals = terminalGroupForMp3ScheduleRepository.findByTerminalGroupIdIn(ids);
                    List<Long> ttsGroupList = mp3Terminals.stream()
                            .collect(Collectors.groupingBy(TerminalGroupForMp3Schedule::getGroupId))
                            .entrySet()
                            .stream()
                            .filter(e -> e.getValue().size() > 1)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());

                    if (terminalGroupId.size() == 1) {
                        List<Long> allGroupIds = mp3Terminals.stream()
                                .map(TerminalGroupForMp3Schedule::getGroupId)
                                .collect(Collectors.toList());
                        ttsGroupList.addAll(allGroupIds);
                    }

                    return mp3ScheduleRepository.findByIdIn(ttsGroupList);
                })
                .orElseGet(() -> mp3ScheduleRepository.findAll());
    }
}
