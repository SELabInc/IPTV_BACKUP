package com.selab.iptv.service;

import com.selab.iptv.model.bean.LiveScheduleDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LiveScheduleService {
    void addSchedule(LiveScheduleDTO dto);
    Page<LiveScheduleDTO> getAllScheduleList(Pageable pageable);
    boolean isExist(String name);
}
