package com.selab.iptv.service;

import com.selab.iptv.model.entity.AudioControlUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AudioControlUnitService {

    Page<AudioControlUnit> geAudioControlUnitList(Pageable pageable);
}
