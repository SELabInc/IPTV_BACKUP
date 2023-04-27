package com.selab.iptv.service;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TTSScheduleDTO;
import com.selab.iptv.model.entity.TTSSchedule;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.model.entity.TerminalGroupForTTSSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface TTSScheduleService {
    void addTTSSchedule(TTSScheduleDTO dto);
    Page<TTSScheduleDTO> getAllTTSScheduleList(Pageable pageable);
    boolean isExist(String name);
    Page<TTSScheduleDTO> getScheduleSearchList(String searchKeyword, Pageable pageable);
    Map<String, Object> getFindName(String name);
    List<TTSSchedule> getTerminalGroups(List<Long> terminalGroupId);
    List<TTSSchedule> getFindAll();
    List<TTSSchedule> getFindById(Long ttsId);
    void deleteByTTSSchedule(Long ttsId);
    void updateTTSSchedule(String title, TTSScheduleDTO dto);
    Page<TTSScheduleDTO> getAllScheduleList(Pageable pageable);
}
