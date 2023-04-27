package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.ScheduleRepository;
import com.selab.iptv.repository.TemplateRepository;
import com.selab.iptv.repository.TerminalGroupForScheduleRepository;
import com.selab.iptv.repository.TerminalGroupListRepository;
import com.selab.iptv.service.ScheduleService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    @Value("${addResult.api}")
    private String schedulerAddResultApi;

    private final ScheduleRepository scheduleRepository;
    private final TerminalGroupListRepository terminalGroupListRepository;
    private final TerminalGroupForScheduleRepository terminalGroupForScheduleRepository;
    private final TemplateRepository templateRepository;
    private final TerminalService terminalGroupService;

    private WebClient apiClient;

    @Override
    public boolean isExist(String name) {
        return scheduleRepository.findByName(name).isPresent();
    }

    public ScheduleDTO entityToDto(Schedule schedule, Long templateId) {
        Type type = templateRepository.findById(templateId).get().getType();
        return ScheduleDTO.builder().description(schedule.getDescription()).id(schedule.getId()).name(schedule.getName()).isSucceed(schedule.getIsSucceed())
                .endDateEntityData(schedule.getEndDate()).startDateEntityData(schedule.getStartDate()).color(schedule.getColor()).daysOfWeek(schedule.getDaysOfWeek())
                .templateListId(schedule.getTemplateId()).registerDate(schedule.getRegisterDate())
                .type(type.getId()).build();
    }

    @Override
    public Page<ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return scheduleRepository.findAll(pageable).map(schedule -> entityToDto(schedule, schedule.getTemplateId()));
    }

    @Override
    public List<Schedule> getFindAll() {
        return scheduleRepository.findAll();
    }

    @Override
    public void addSchedule(ScheduleDTO dto) {
        LocalDateTime start = LocalDateTime.parse(dto.getStartDate());
        Schedule schedule = new Schedule().builder().isSucceed("F").description(dto.getDescription()).startDate(LocalDateTime.parse(dto.getStartDate()))
                .endDate(LocalDateTime.parse(dto.getEndDate())).registerDate(LocalDateTime.now()).daysOfWeek(dto.getDaysOfWeek())
                .templateId(Long.valueOf(dto.getTemplateIdList().get(0))).name(dto.getName()).color(dto.getColor()).build();
        Long scheduleId = scheduleRepository.save(schedule).getId();

        insertTerminalGroupIdForSchedule(scheduleId, dto);

        //TODO  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//                .baseUrl(schedulerAddResultApi)
//                .clientConnector(new ReactorClientHttpConnector(client))
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/add?id="+scheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.info("schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("Schedule api response = ", responseString);
    }

    private void insertTerminalGroupIdForSchedule(Long scheduleId, ScheduleDTO dto) {
        for (int i = 0; i < dto.getTerminalGroupIdList().size(); i++) {
            TerminalGroupForSchedule terminalGroupForSchedule = new TerminalGroupForSchedule().builder()
                    .groupId(scheduleId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(Instant.now()).build();
            terminalGroupForScheduleRepository.save(terminalGroupForSchedule);
        }
    }

    @Override
    public void deleteBySchedule(Long scheduleId) {
        List<TerminalGroupForSchedule> terminalGroupForSchedules = terminalGroupForScheduleRepository.findByGroupId(scheduleId);
        for (TerminalGroupForSchedule terminalGroupForSchedule : terminalGroupForSchedules) {
            terminalGroupForScheduleRepository.deleteById(terminalGroupForSchedule.getId());
        }
        scheduleRepository.deleteById(scheduleId);
    }

    @Override
    @Transactional
    public void updateSchedule(String name, ScheduleDTO dto) {
        Schedule schedules = scheduleRepository.findAllByName(name);
        schedules.setColor(dto.getColor());
        schedules.setDescription(dto.getDescription());
        schedules.setName(dto.getName());
        schedules.setDaysOfWeek(dto.getDaysOfWeek());
        schedules.setStartDate(LocalDateTime.parse(dto.getStartDate()));
        schedules.setEndDate(LocalDateTime.parse(dto.getEndDate()));
        scheduleRepository.save(schedules);
    }

    @Override
    public Map<String, Object> getFindName(String name) {
        Schedule schedule = scheduleRepository.findAllByName(name);
        List<TerminalGroupForSchedule> schedulesTerminal = terminalGroupForScheduleRepository.findByGroupId(schedule.getId());
        Long templateId = schedule.getTemplateId();

        List<Long> ids = schedulesTerminal.stream()
                .map(TerminalGroupForSchedule::getTerminalGroupId)
                .collect(Collectors.toList());

        List<TerminalGroup> terminalGroupList = terminalGroupService.getTerminalGroupName(ids);
        List<String> names = terminalGroupList.stream()
                .map(TerminalGroup::getName)
                .collect(Collectors.toList());

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("scheduleDTO", entityToDto(schedule, templateId));
        resultMap.put("terminalGroupName", names);
        return resultMap;
    }

    @Override
    public List<Schedule> getFindById(Long scheduleId) {
        return scheduleRepository.findAllById(scheduleId);
    }

    @Override
    public Page<ScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable) {
        Page<Schedule> scheduleList = scheduleRepository.findByNameContaining(searchKeyword, pageable);
        return scheduleList.map(schedule -> entityToDto(schedule, schedule.getTemplateId()));
    }

    @Override
    public List<Schedule> getTerminalGroups(List<Long> terminalGroupId) {
        return Optional.ofNullable(terminalGroupId)
                .filter(ids -> !ids.isEmpty())
                .map(ids -> {
                    List<TerminalGroupForSchedule> schedulesTerminals = terminalGroupForScheduleRepository.findByTerminalGroupIdIn(ids);
                    List<Long> scheduleGroupList = schedulesTerminals.stream()
                            .collect(Collectors.groupingBy(TerminalGroupForSchedule::getGroupId))
                            .entrySet()
                            .stream()
                            .filter(e -> e.getValue().size() > 1)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());

                    if (terminalGroupId.size() == 1) {
                        List<Long> allGroupIds = schedulesTerminals.stream()
                                .map(TerminalGroupForSchedule::getGroupId)
                                .collect(Collectors.toList());
                        scheduleGroupList.addAll(allGroupIds);
                    }

//                    if (terminalGroupId.size() > 1) {
//                        schedulesTerminals.stream()
//                                .collect(Collectors.groupingBy(TerminalGroupForSchedule::getGroupId))
//                                .entrySet().stream()
//                                .filter(e -> e.getValue().size() > 1)
//                                .collect(Collectors.toList());
//                    }
//                    List<Long> scheduleGroupList = schedulesTerminals.stream()
//                            .map(TerminalGroupForSchedule::getGroupId)
//                            .collect(Collectors.toList());

                    return scheduleRepository.findByIdIn(scheduleGroupList);
                })
                .orElseGet(() -> scheduleRepository.findAll());
    }
}
