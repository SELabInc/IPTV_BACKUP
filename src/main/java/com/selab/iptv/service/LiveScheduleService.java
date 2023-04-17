package com.selab.iptv.service;

import com.selab.iptv.model.bean.LiveScheduleDTO;
import com.selab.iptv.model.entity.LiveSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LiveScheduleService {
    void addSchedule(LiveScheduleDTO dto);
    Page<LiveScheduleDTO> getAllScheduleList(Pageable pageable);
    boolean isExist(String name);
    LiveScheduleDTO getFindName(String name);
    List<LiveSchedule> getFindAll();
    List<LiveSchedule> getFindById(Long liveId);
    void deleteByLiveSchedule(Long liveId);
    void updateLiveSchedule(LiveScheduleDTO dto);
    List<LiveSchedule> getTerminalGroupList(Long terminalGroup);
}
