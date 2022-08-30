package com.selab.iptv.service;

import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AudioControlUnitService {

    Page<AudioControlUnit> geAudioControlUnitList(Pageable pageable);
    Optional<AudioControlUnit> getAudioControlUnit(long id);
}
