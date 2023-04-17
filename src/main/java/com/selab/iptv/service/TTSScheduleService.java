package com.selab.iptv.service;

import com.selab.iptv.model.bean.TTSScheduleDTO;
import com.selab.iptv.model.entity.TTSSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TTSScheduleService {
    void addTTSSchedule(TTSScheduleDTO dto);
    Page<TTSScheduleDTO> getAllTTSScheduleList(Pageable pageable);
    boolean isExist(String name);
    TTSScheduleDTO getFindName(String name);
    List<TTSSchedule> getFindAll();
    List<TTSSchedule> getFindById(Long ttsId);
    void deleteByTTSSchedule(Long ttsId);
    void updateTTSSchedule(TTSScheduleDTO dto);
    List<TTSSchedule> getTerminalGroupList(Long terminalGroup);
}
