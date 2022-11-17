package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.Mp3ScheduleDTO;
import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.MP3Schedule;
import com.selab.iptv.model.entity.Schedule;
import com.selab.iptv.model.entity.Type;
import com.selab.iptv.repository.MP3ScheduleRepository;
import com.selab.iptv.repository.Mp3TerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForMp3ScheduleRepository;
import com.selab.iptv.service.Mp3SchedulerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class Mp3SchedulerServiceImpl implements Mp3SchedulerService {
    private final MP3ScheduleRepository mp3ScheduleRepository;
    private final Mp3TerminalGroupListRepository mp3TerminalGroupListRepository;
    private final TerminalGroupForMp3ScheduleRepository terminalGroupForMp3ScheduleRepository;

    public Mp3ScheduleDTO entityToDto(MP3Schedule mp3){
        return Mp3ScheduleDTO.builder().id(mp3.getId()).mp3Id(mp3.getMp3Id()).terminalGroupId(mp3.getTerminalGroupId())
                .startDateEntityData(mp3.getStartDate()).endDateEntityData(mp3.getEndDate())
                .description(mp3.getDescription()).name(mp3.getName()).registerDate(mp3.getRegisterDate()).build();
    }


    @Override
    public void addSchedule(Mp3ScheduleDTO dto) {

    }

    @Override
    public Page<Mp3ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return mp3ScheduleRepository.findAll(pageable).map(mp3Schedule -> entityToDto(mp3Schedule));
    }

    @Override
    public boolean isExist(String name) {
        return mp3ScheduleRepository.findByName(name).isPresent();
    }
}
