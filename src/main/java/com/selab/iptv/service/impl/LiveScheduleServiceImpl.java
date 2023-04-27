package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.LiveScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.LiveScheduleRepository;
import com.selab.iptv.repository.LiveTerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForLiveScheduleRepository;
import com.selab.iptv.service.LiveScheduleService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class LiveScheduleServiceImpl implements LiveScheduleService {

    @Value("${addResult.api}")
    private String schedulerAddResultApi;

    private final LiveScheduleRepository liveScheduleRepository;
    private final LiveTerminalGroupListRepository liveTerminalGroupListRepository;
    private final TerminalGroupForLiveScheduleRepository terminalGroupForLiveScheduleRepository;
    private final TerminalService terminalGroupService;

    private WebClient apiClient;

    public LiveScheduleDTO entityToDto(LiveSchedule schedule){
        return LiveScheduleDTO.builder()
                .id(schedule.getId()).streamingId(schedule.getStreamingId()).daysOfWeek(schedule.getDaysOfWeek())
                .startDateEntityData(schedule.getStartDate()).color(schedule.getColor()).isSucceed(schedule.getIsSucceed()).endDateEntityData(schedule.getEndDate())
                .registerDate(schedule.getRegisterDate()).name(schedule.getName()).description(schedule.getDescription())
                .build();
    }
    @Override
    public Page<LiveScheduleDTO> getAllScheduleList(Pageable pageable) {
        return liveScheduleRepository.findAll(pageable).map(streaming -> entityToDto(streaming));
    }

    @Override
    public boolean isExist(String name) {
        return liveScheduleRepository.findByName(name).isPresent();
    }

    public Instant stringToInstantDate(String date){
        LocalDateTime loc = LocalDateTime.parse(date);
        return loc.toInstant(ZoneOffset.UTC);
    }
//string -> instant -> localdatetime
    public LocalDateTime instantToLoc(Instant date){
        return LocalDateTime.ofInstant(date, ZoneOffset.UTC);
    }

    public LocalDateTime dateConvert(String date){
        LocalDateTime loc = LocalDateTime.parse(date);
        Instant instant = loc.toInstant(ZoneOffset.UTC);
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }


    @Override
    public void addSchedule(LiveScheduleDTO dto) {
        LiveSchedule liveSchedule = LiveSchedule.builder().description(dto.getDescription()).name(dto.getName()).streamingId(Long.valueOf(dto.getStreamingIdList().get(0)))
                .isSucceed("F").startDate(dateConvert(dto.getStartDate())).endDate(dateConvert(dto.getEndDate())).registerDate(LocalDateTime.now())
                .color(dto.getColor()).daysOfWeek(dto.getDaysOfWeek()).build();
        Long liveScheduleId = liveScheduleRepository.save(liveSchedule).getId();

        insertTerminalGroupIdForLiveSchedule(liveScheduleId, dto);

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (아직 응답값 추가되지않음)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//                .baseUrl(schedulerAddResultApi)
//                .clientConnector(new ReactorClientHttpConnector(client))
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/liveSchedule/add?id="+liveScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" LIVE schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("LIVE Schedule api response = ", responseString);
    }

    private void insertTerminalGroupIdForLiveSchedule(Long scheduleTerminalGroupListId, LiveScheduleDTO dto) {
        for(int i = 0; i < dto.getTerminalGroupIdList().size(); i++){
            TerminalGroupForLiveSchedule liveSchedule = new TerminalGroupForLiveSchedule().builder()
                    .groupId(scheduleTerminalGroupListId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForLiveScheduleRepository.save(liveSchedule);
        }
    }

    @Override
    public Map<String, Object> getFindName(String name) {
        LiveSchedule liveSchedule = liveScheduleRepository.findAllByName(name);
        List<TerminalGroupForLiveSchedule> liveTerminal = terminalGroupForLiveScheduleRepository.findByGroupId(liveSchedule.getId());
        List<Long> ids = liveTerminal.stream()
                .map(TerminalGroupForLiveSchedule::getTerminalGroupId)
                .collect(Collectors.toList());

        List<TerminalGroup> terminalGroupList = terminalGroupService.getTerminalGroupName(ids);
        List<String> names = terminalGroupList.stream()
                .map(TerminalGroup::getName)
                .collect(Collectors.toList());

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("liveScheduleDTO", entityToDto(liveSchedule));
        resultMap.put("terminalGroupName", names);
        return resultMap;
    }

    @Override
    public List<LiveSchedule> getFindAll() {
        return liveScheduleRepository.findAll();
    }

    @Override
    public List<LiveSchedule> getFindById(Long liveId) {
        return liveScheduleRepository.findAllById(liveId);
    }

    @Override
    public void deleteByLiveSchedule(Long liveId) {
        List<TerminalGroupForLiveSchedule> terminalGroupForLiveSchedules = terminalGroupForLiveScheduleRepository.findByGroupId(liveId);
        for(TerminalGroupForLiveSchedule terminalGroupForLiveSchedule : terminalGroupForLiveSchedules){
            terminalGroupForLiveScheduleRepository.deleteById(terminalGroupForLiveSchedule.getId());
        }
        liveScheduleRepository.deleteById(liveId);
    }

    @Override
    @Transactional
    public void updateLiveSchedule(String name, LiveScheduleDTO dto) {
        LiveSchedule liveSchedule = liveScheduleRepository.findAllByName(name);
        liveSchedule.setDescription(dto.getDescription());
        liveSchedule.setColor(dto.getColor());
        liveSchedule.setName(dto.getName());
        liveSchedule.setDaysOfWeek(dto.getDaysOfWeek());
        liveSchedule.setStartDate(LocalDateTime.parse(dto.getStartDate()));
        liveSchedule.setEndDate(LocalDateTime.parse(dto.getEndDate()));

        liveScheduleRepository.save(liveSchedule);
    }

    @Override
    public List<LiveSchedule> getTerminalGroups(List<Long> terminalGroupId) {
        return Optional.ofNullable(terminalGroupId)
                .filter(ids -> !ids.isEmpty())
                .map(ids -> {
                    List<TerminalGroupForLiveSchedule> ttsTerminals = terminalGroupForLiveScheduleRepository.findByTerminalGroupIdIn(ids);
                    List<Long> ttsGroupList = ttsTerminals.stream()
                            .collect(Collectors.groupingBy(TerminalGroupForLiveSchedule::getGroupId))
                            .entrySet()
                            .stream()
                            .filter(e -> e.getValue().size() > 1)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());

                    if (terminalGroupId.size() == 1) {
                        List<Long> allGroupIds = ttsTerminals.stream()
                                .map(TerminalGroupForLiveSchedule::getGroupId)
                                .collect(Collectors.toList());
                        ttsGroupList.addAll(allGroupIds);
                    }

                    return liveScheduleRepository.findByIdIn(ttsGroupList);
                })
                .orElseGet(() -> liveScheduleRepository.findAll());
    }

    @Override
    public Page<LiveScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable) {
        Page<LiveSchedule> schedules = liveScheduleRepository.findByNameContaining(searchKeyword, pageable);
        return schedules.map(schedule -> entityToDto(schedule));
    }
}
