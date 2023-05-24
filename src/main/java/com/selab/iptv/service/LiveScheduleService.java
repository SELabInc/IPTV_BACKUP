package com.selab.iptv.service;

import com.selab.iptv.model.bean.LiveScheduleDTO;
import com.selab.iptv.model.entity.LiveSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface LiveScheduleService {
    void addSchedule(LiveScheduleDTO dto);
    Page<LiveScheduleDTO> getAllScheduleList(Pageable pageable);
    boolean isExist(String name);
    Map<String, Object> getFindName(String name);
    List<LiveSchedule> getFindAll();
    List<LiveSchedule> getFindById(Long liveId);
    void deleteByLiveSchedule(Long liveId);
    void updateLiveSchedule(String name, LiveScheduleDTO dto);
    List<LiveSchedule> getTerminalGroups(List<Long> terminalGroupId);
    Page<LiveScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable);
}
