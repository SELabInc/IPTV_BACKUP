package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final TerminalGroupListRepository terminalGroupListRepository;
    private final TerminalGroupForScheduleRepository terminalGroupForScheduleRepository;
    private final TemplateListRepository templateListRepository;
    private final TemplateForScheduleRepository templateForScheduleRepository;

    public ScheduleDTO entityToDto(Schedule schedule){
        return ScheduleDTO.builder().description(schedule.getDescription()).id(schedule.getId())
                .endDateEntityData(schedule.getEndDate()).startDateEntityData(schedule.getStartDate())
                .templateListId(schedule.getTemplateId()).terminalGroupId(schedule.getTerminalGroupId()).registerDate(schedule.getRegisterDate()).build();
    }
    @Override
    public Page<ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return scheduleRepository.findAll(pageable).map(schedule -> entityToDto(schedule));
    }
    @Override
    public void addSchedule(ScheduleDTO dto) {
        Long terminalGroupForSchedule_groupId;
        Long templateForSchedule_groupId;

        Schedule schedule = new Schedule().builder()
                .isSucceed("F").description(dto.getDescription()).startDate(LocalDateTime.parse(dto.getStartDate())).endDate(LocalDateTime.parse(dto.getEndDate())).registerDate(LocalDateTime.now()).build();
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


        //todo templateId List save 다중 선택일지 아닐지 확인 필요함
        Optional<Integer> lastGroupIdTemplateForSchedule = templateForScheduleRepository.getLastGroupId();
        if(lastGroupIdTemplateForSchedule.isEmpty()){
            templateForSchedule_groupId = 1L;
            dto.getTemplateIdList().stream().map(s -> new TemplateForSchedule().builder()
                    .groupId(templateForSchedule_groupId).templateId(Long.valueOf(s))
                    .registerDate(LocalDateTime.now()).build()).forEach(templateForScheduleRepository::save);
        }else{
            templateForSchedule_groupId = Long.valueOf(lastGroupIdTemplateForSchedule.get() + 1);
            dto.getTemplateIdList().stream().map(s -> new TemplateForSchedule().builder()
                    .groupId(templateForSchedule_groupId).templateId(Long.valueOf(s))
                    .registerDate(LocalDateTime.now()).build()).forEach(templateForScheduleRepository::save);
        }
        TemplateList templateList = new TemplateList().builder()
                .templateGroupId(templateForSchedule_groupId).scheduleId(scheduleId).registerDate(LocalDateTime.now()).build();
        Long templateListId = templateListRepository.save(templateList).getId();


        Optional<Schedule> finalSchedule = scheduleRepository.findById(scheduleId);
        finalSchedule.get().setTerminalGroupId(terminalGroupListId);
        finalSchedule.get().setTemplateId(templateListId);
        scheduleRepository.save(finalSchedule.get());

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경
    }



}
