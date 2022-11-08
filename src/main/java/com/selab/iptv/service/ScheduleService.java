package com.selab.iptv.service;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TvDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ScheduleService {

    void addSchedule(ScheduleDTO dto);
    Page<ScheduleDTO> getAllScheduleList(Pageable pageable);
}
