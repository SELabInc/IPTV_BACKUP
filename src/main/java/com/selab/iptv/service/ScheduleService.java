package com.selab.iptv.service;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface ScheduleService {
    void addSchedule(ScheduleDTO dto);
    Page<ScheduleDTO> getAllScheduleList(Pageable pageable);
    List<Schedule> getFindAll();
    boolean isExist(String name);
    Map<String, Object> getFindName(String name);
    List<Schedule> getFindById(Long scheduleId);
    void deleteBySchedule(Long scheduleId);
    void updateSchedule(String name, ScheduleDTO dto);
    Page<ScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable);
    List<Schedule> getTerminalGroups(List<Long> terminalGroupId);
}
