package com.selab.iptv.service;

import com.selab.iptv.model.bean.Mp3ScheduleDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Mp3SchedulerService {

    void addSchedule(Mp3ScheduleDTO dto);
    Page<Mp3ScheduleDTO> getAllScheduleList(Pageable pageable);
    boolean isExist(String name);
}
