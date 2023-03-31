package com.selab.iptv.service;

import com.selab.iptv.model.bean.AudioControlUnitDTO;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.AudioControlUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AudioControlUnitService {

    Page<AudioControlUnit> geAudioControlUnitList(Pageable pageable);
    Optional<AudioControlUnit> getAudioControlUnit(long id);
    boolean isExist(String name);
    void addAcuData(AudioControlUnitDTO dto);
    void updateAcuData(Long id, AudioControlUnitDTO dto);
    void removeAcuData(Long id);
    List<AudioControlUnit> getAllAudioControlUnitList();
    List<TerminalDTO> getAllTerminalList(Long id);
    void updateDeletedTerminalAcuId(List<Long> ids);
    Page<AudioControlUnit> getAudioControlSearchList(String searchKeyword, Pageable pageable);
}
