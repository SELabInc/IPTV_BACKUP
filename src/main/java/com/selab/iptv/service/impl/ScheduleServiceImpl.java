package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.ScheduleRepository;
import com.selab.iptv.repository.TemplateRepository;
import com.selab.iptv.repository.TerminalGroupForScheduleRepository;
import com.selab.iptv.repository.TerminalGroupListRepository;
import com.selab.iptv.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.net.ConnectException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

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

    private WebClient apiClient;

    @Override
    public boolean isExist(String name) {
        return scheduleRepository.findByName(name).isPresent();
    }

    public ScheduleDTO entityToDto(Schedule schedule, Long templateId){
        Type type = templateRepository.findById(templateId).get().getType();
        return ScheduleDTO.builder().description(schedule.getDescription()).id(schedule.getId()).name(schedule.getName()).isSucceed(schedule.getIsSucceed())
                .endDateEntityData(schedule.getEndDate()).startDateEntityData(schedule.getStartDate()).color(schedule.getColor()).daysOfWeek(schedule.getDaysOfWeek())
                .templateListId(schedule.getTemplateId()).terminalGroupId(schedule.getTerminalGroupId()).registerDate(schedule.getRegisterDate())
                .type(type.getId()).build();
    }

    @Override
    public Page<ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return scheduleRepository.findAll(pageable).map(schedule -> entityToDto(schedule,schedule.getTemplateId()));
    }

    @Override
    public List<Schedule> getFindAll() {
        return scheduleRepository.findAll();
    }

    @Override
    public void addSchedule(ScheduleDTO dto) {
        Long terminalGroupForSchedule_groupId;
        LocalDateTime start = LocalDateTime.parse(dto.getStartDate());
        Schedule schedule = new Schedule().builder().isSucceed("F").description(dto.getDescription()).startDate(LocalDateTime.parse(dto.getStartDate()))
                .endDate(LocalDateTime.parse(dto.getEndDate())).registerDate(LocalDateTime.now()).daysOfWeek(dto.getDaysOfWeek())
                .templateId(Long.valueOf(dto.getTemplateIdList().get(0))).name(dto.getName()).color(dto.getColor()).build();
        Long scheduleId = scheduleRepository.save(schedule).getId();

        //terminalGroupId List save
        Optional<Integer> lastGroupIdTerminalGroupForSchedule = terminalGroupForScheduleRepository.getLastGroupId();

        if(lastGroupIdTerminalGroupForSchedule.isEmpty()){
            terminalGroupForSchedule_groupId = 1L;
            insertTerminalGroupIdForSchedule(dto, terminalGroupForSchedule_groupId);
        }else{
            terminalGroupForSchedule_groupId = Long.valueOf(lastGroupIdTerminalGroupForSchedule.get() + 1);
            insertTerminalGroupIdForSchedule(dto, terminalGroupForSchedule_groupId);
        }

        TerminalGroupList terminalGroupList = new TerminalGroupList().builder()
                .terminalGroupForScheduleGroupId(terminalGroupForSchedule_groupId).scheduleId(scheduleId).registerDate(Instant.now()).build();
        Long terminalGroupListId = terminalGroupListRepository.save(terminalGroupList).getId();

        Optional<Schedule> finalSchedule = scheduleRepository.findById(scheduleId);
        finalSchedule.get().setTerminalGroupId(terminalGroupListId);
        scheduleRepository.save(finalSchedule.get());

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

    private void insertTerminalGroupIdForSchedule(ScheduleDTO dto, Long terminalGroupForSchedule_groupId) {
        for(int i = 0; i < dto.getTerminalGroupIdList().size(); i++){
            TerminalGroupForSchedule terminalGroupForSchedule = new TerminalGroupForSchedule().builder()
                    .groupId(terminalGroupForSchedule_groupId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(Instant.now()).build();
            terminalGroupForScheduleRepository.save(terminalGroupForSchedule);
        }
    }
    @Override
    public void deleteBySchedule(Long scheduleId){
        scheduleRepository.deleteById(scheduleId);
    }

    @Override
    public void updateSchedule(ScheduleDTO dto) {
        Schedule schedule = Schedule.builder()
                    .id(dto.getId())
                    .color(dto.getColor())
                    .isSucceed(dto.getIsSucceed())
                    .description(dto.getDescription())
                    .terminalGroupId(dto.getTerminalGroupId())
                    .templateId(dto.getTemplateListId())
                    .name(dto.getName())
                    .daysOfWeek(dto.getDaysOfWeek())
                    .terminalGroupId(dto.getTerminalGroupId())
                    .startDate(LocalDateTime.parse(dto.getStartDate()))
                    .endDate(LocalDateTime.parse(dto.getEndDate()))
                    .registerDate(LocalDateTime.now(ZoneId.of("Asia/Seoul")))
                    .build();

         scheduleRepository.save(schedule);
    }

    @Override
    public ScheduleDTO getFindName(String name) {
        Schedule schedule = scheduleRepository.findAllByName(name);
        Long templateId = schedule.getTemplateId();
        return entityToDto(schedule, templateId);
    }

    @Override
    public List<Schedule> getFindById(Long scheduleId) {
        return scheduleRepository.findAllById(scheduleId);
    }


}
