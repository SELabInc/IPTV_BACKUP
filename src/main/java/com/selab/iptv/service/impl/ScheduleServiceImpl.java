package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.Schedule;
import com.selab.iptv.repository.ScheduleRepository;
import com.selab.iptv.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    @Override
    public void addSchedule(ScheduleDTO dto) {
        Schedule schedule = DTOToEntity(dto);
        scheduleRepository.save(schedule);
    }

    Schedule DTOToEntity(ScheduleDTO dto){
        Schedule schedule = new Schedule().builder()
                .endDate(dto.getEndDate()).startDate(dto.getStartDate()).name(dto.getName())
                .description(dto.getDescription()).templateId(dto.getTemplateId()).terminalGroupId(dto.getTerminalGroupId())
                .build();
        return schedule;
    }

}
