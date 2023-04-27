package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TTSScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.TTSScheduleRepository;
import com.selab.iptv.repository.TTSTerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForTTSScheduleRepository;
import com.selab.iptv.service.TTSScheduleService;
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
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TTSScheduleServiceImpl implements TTSScheduleService {
    private WebClient apiClient;

    @Value("${addResult.api}")
    private String schedulerAddResultApi;
    private final TTSScheduleRepository ttsScheduleRepository;
    private final TTSTerminalGroupListRepository ttsTerminalGroupListRepo;
    private final TerminalGroupForTTSScheduleRepository terminalGroupForTTSScheduleRepository;
    private final TerminalService terminalGroupService;

    public TTSScheduleDTO entityToDto(TTSSchedule ttsSchedule) {
        return TTSScheduleDTO.builder().id(ttsSchedule.getId()).ttsId(ttsSchedule.getTtsId()).daysOfWeek(ttsSchedule.getDaysOfWeek())
                .startDateEntityData(ttsSchedule.getStartDate()).endDateEntityData(ttsSchedule.getEndDate()).description(ttsSchedule.getDescription())
                .name(ttsSchedule.getName()).isSucceed(ttsSchedule.getIsSucceed()).registerDate(ttsSchedule.getRegisterDate()).color(ttsSchedule.getColor()).build();
    }

    @Override
    public List<TTSSchedule> getFindAll() {
        return ttsScheduleRepository.findAll();
    }

    @Override
    public void addTTSSchedule(TTSScheduleDTO dto) {
        TTSSchedule ttsSchedule = new TTSSchedule().builder().ttsId(Long.valueOf(dto.getTtsList().get(0))).daysOfWeek(dto.getDaysOfWeek())
                .startDate(LocalDateTime.parse(dto.getStartDate())).endDate(LocalDateTime.parse(dto.getEndDate())).description(dto.getDescription())
                .name(dto.getName()).isSucceed("F").registerDate(LocalDateTime.now()).color(dto.getColor()).build();
        Long ttsScheduleId = ttsScheduleRepository.save(ttsSchedule).getId();

        insertTerminalGroupIdLIstForTtsSchedule(ttsScheduleId, dto);

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//        .baseUrl(schedulerAddResultApi)
//        .clientConnector(new ReactorClientHttpConnector(client))
//        .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//        .build();
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/tts/add?id="+ttsScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" TTS schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("TTS Schedule api response {} ", responseString);
    }

    private void insertTerminalGroupIdLIstForTtsSchedule(Long ttsScheduleId, TTSScheduleDTO dto) {
        for (int i = 0; i < dto.getTerminalGroupIdList().size(); i++) {
            TerminalGroupForTTSSchedule forTtsSchedule = new TerminalGroupForTTSSchedule().builder()
                    .groupId(ttsScheduleId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForTTSScheduleRepository.save(forTtsSchedule);
        }
    }

    @Override
    public Page<TTSScheduleDTO> getAllTTSScheduleList(Pageable pageable) {
        return ttsScheduleRepository.findAll(pageable).map(ttsSchedule -> entityToDto(ttsSchedule));
    }

    @Override
    public boolean isExist(String name) {
        return ttsScheduleRepository.findByName(name).isPresent();
    }

    @Override
    public Map<String, Object> getFindName(String name) {
        TTSSchedule ttsSchedule = ttsScheduleRepository.findAllByName(name);
        List<TerminalGroupForTTSSchedule> ttsTerminal = terminalGroupForTTSScheduleRepository.findByGroupId(ttsSchedule.getId());
        List<Long> ids = ttsTerminal.stream()
                .map(TerminalGroupForTTSSchedule::getTerminalGroupId)
                .collect(Collectors.toList());

        List<TerminalGroup> terminalGroupList = terminalGroupService.getTerminalGroupName(ids);
        List<String> names = terminalGroupList.stream()
                .map(TerminalGroup::getName)
                .collect(Collectors.toList());

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("ttsScheduleDTO", entityToDto(ttsSchedule));
        resultMap.put("terminalGroupName", names);
        return resultMap;
    }

    public List<TTSSchedule> getTerminalGroups(List<Long> terminalGroupId) {
        return Optional.ofNullable(terminalGroupId)
                .filter(ids -> !ids.isEmpty())
                .map(ids -> {
                    List<TerminalGroupForTTSSchedule> ttsTerminals = terminalGroupForTTSScheduleRepository.findByTerminalGroupIdIn(ids);
                    List<Long> ttsGroupList = ttsTerminals.stream()
                            .collect(Collectors.groupingBy(TerminalGroupForTTSSchedule::getGroupId))
                            .entrySet()
                            .stream()
                            .filter(e -> e.getValue().size() > 1)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());

                    if (terminalGroupId.size() == 1) {
                        List<Long> allGroupIds = ttsTerminals.stream()
                                .map(TerminalGroupForTTSSchedule::getGroupId)
                                .collect(Collectors.toList());
                        ttsGroupList.addAll(allGroupIds);
                    }

                    return ttsScheduleRepository.findByIdIn(ttsGroupList);
                })
                .orElseGet(() -> ttsScheduleRepository.findAll());
    }

    @Override
    public List<TTSSchedule> getFindById(Long ttsId) {
        return ttsScheduleRepository.findAllById(ttsId);
    }

    @Override
    public Page<TTSScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable) {
        Page<TTSSchedule> scheduleList = ttsScheduleRepository.findByNameContaining(searchKeyword, pageable);
        return scheduleList.map(schedule -> entityToDto(schedule));
    }

    @Override
    public void deleteByTTSSchedule(Long ttsId) {
        List<TerminalGroupForTTSSchedule> terminalGroupForTTSSchedules = terminalGroupForTTSScheduleRepository.findByGroupId(ttsId);
        for(TerminalGroupForTTSSchedule terminalGroupForTTSSchedule : terminalGroupForTTSSchedules){
            terminalGroupForTTSScheduleRepository.deleteById(terminalGroupForTTSSchedule.getId());
        }
        ttsScheduleRepository.deleteById(ttsId);
    }

    @Override
    @Transactional
    public void updateTTSSchedule(String name, TTSScheduleDTO dto) {
        TTSSchedule ttsSchedule = ttsScheduleRepository.findAllByName(name);
        ttsSchedule.setDescription(dto.getDescription());
        ttsSchedule.setColor(dto.getColor());
        ttsSchedule.setName(dto.getName());
        ttsSchedule.setDaysOfWeek(dto.getDaysOfWeek());
        ttsSchedule.setStartDate(LocalDateTime.parse(dto.getStartDate()));
        ttsSchedule.setEndDate(LocalDateTime.parse(dto.getEndDate()));
    }

    @Override
    public Page<TTSScheduleDTO> getAllScheduleList(Pageable pageable) {
        return ttsScheduleRepository.findAll(pageable).map(schedule -> entityToDto(schedule));
    }
}
