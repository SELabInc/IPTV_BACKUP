package com.selab.iptv.service;

import com.selab.iptv.model.bean.Mp3ScheduleDTO;
import com.selab.iptv.model.entity.MP3Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface Mp3ScheduleService {
    void addSchedule(Mp3ScheduleDTO dto);
    Page<Mp3ScheduleDTO> getAllScheduleList(Pageable pageable);
    boolean isExist(String name);
    Mp3ScheduleDTO getFindName(String name);
    List<MP3Schedule> getFindAll();
    List<MP3Schedule> getFindById(Long mp3Id);
    void deleteByMp3Schedule(Long mp3Id);
    void updateMp3Schedule(Mp3ScheduleDTO dto);
    List<MP3Schedule> getTerminalGroupList(Long terminalGroup);
}
