package com.selab.iptv.service;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TTSScheduleDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TTSScheduleService {
    void addTTSSchedule(TTSScheduleDTO dto);
    Page<TTSScheduleDTO> getAllTTSScheduleList(Pageable pageable);
    boolean isExist(String name);
}
