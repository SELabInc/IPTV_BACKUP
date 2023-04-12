package com.selab.iptv.service;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ScheduleService {

    void addSchedule(ScheduleDTO dto);
    Page<ScheduleDTO> getAllScheduleList(Pageable pageable);
    List<Schedule> getFindAll();
    List<Schedule> getTerminalGroupList(Long terminalGroup);
    boolean isExist(String name);
    ScheduleDTO getFindName(String name);
    List<Schedule> getFindById(Long scheduleId);
    void deleteBySchedule(Long scheduleId);
    void updateSchedule(ScheduleDTO dto);
    Page<ScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable);
}
