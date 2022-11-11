package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    @Value("${scheduler.addResult.api}")
    private String schedulerAddResultApi;

    private final ScheduleRepository scheduleRepository;
    private final TerminalGroupListRepository terminalGroupListRepository;
    private final TerminalGroupForScheduleRepository terminalGroupForScheduleRepository;
    @Override
    public boolean isExist(String name) {
        return scheduleRepository.findByName(name).isPresent();
    }

    public ScheduleDTO entityToDto(Schedule schedule, Long templateId){
        return ScheduleDTO.builder().description(schedule.getDescription()).id(schedule.getId()).name(schedule.getName())
                .endDateEntityData(schedule.getEndDate()).startDateEntityData(schedule.getStartDate())
                .templateListId(schedule.getTemplateId()).terminalGroupId(schedule.getTerminalGroupId()).registerDate(schedule.getRegisterDate())
                .type(templateId).build();
    }
    @Override
    public Page<ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return scheduleRepository.findAll(pageable).map(schedule -> entityToDto(schedule,schedule.getTemplateId()));
    }

    @Override
    public void addSchedule(ScheduleDTO dto) {
        Long terminalGroupForSchedule_groupId;

        Schedule schedule = new Schedule().builder()
                .isSucceed("F").description(dto.getDescription()).startDate(LocalDateTime.parse(dto.getStartDate()))
                .endDate(LocalDateTime.parse(dto.getEndDate())).registerDate(LocalDateTime.now())
                .templateId(Long.valueOf(dto.getTemplateIdList().get(0))).name(dto.getName()).build();
        Long scheduleId = scheduleRepository.save(schedule).getId();

        //terminalGroupId List save
        Optional<Integer> lastGroupIdTerminalGroupForSchedule = terminalGroupForScheduleRepository.getLastGroupId();

        if(lastGroupIdTerminalGroupForSchedule.isEmpty()){
            terminalGroupForSchedule_groupId = 1L;
            for(int i =0; i < dto.getTerminalGroupIdList().size(); i++){
                TerminalGroupForSchedule terminalGroupForSchedule = new TerminalGroupForSchedule().builder()
                        .groupId(terminalGroupForSchedule_groupId)
                        .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                        .registerDate(Instant.now()).build();
                terminalGroupForScheduleRepository.save(terminalGroupForSchedule);
            }
        }else{
            terminalGroupForSchedule_groupId = Long.valueOf(lastGroupIdTerminalGroupForSchedule.get() + 1);
            for(int i =0; i < dto.getTerminalGroupIdList().size(); i++){
                TerminalGroupForSchedule terminalGroupForSchedule = new TerminalGroupForSchedule().builder()
                        .groupId(terminalGroupForSchedule_groupId)
                        .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                        .registerDate(Instant.now()).build();
                terminalGroupForScheduleRepository.save(terminalGroupForSchedule);
            }
        }
        TerminalGroupList terminalGroupList = new TerminalGroupList().builder()
                .terminalGroupForScheduleGroupId(terminalGroupForSchedule_groupId).scheduleId(scheduleId).registerDate(Instant.now()).build();
        Long terminalGroupListId = terminalGroupListRepository.save(terminalGroupList).getId();

        Optional<Schedule> finalSchedule = scheduleRepository.findById(scheduleId);
        finalSchedule.get().setTerminalGroupId(terminalGroupListId);
        scheduleRepository.save(finalSchedule.get());

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
        WebClient.ResponseSpec response = WebClient.create().get()
                .uri(uriBuilder ->
                        uriBuilder.path(schedulerAddResultApi.trim())
                                .queryParam("id", scheduleId)
                                .build()
                ).retrieve();
        log.info("schedule api response = ", response);
    }
}
