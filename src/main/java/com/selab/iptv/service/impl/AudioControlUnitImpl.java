package com.selab.iptv.service.impl;

import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.repository.AudioControlUnitRepository;
import com.selab.iptv.service.AudioControlUnitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AudioControlUnitImpl implements AudioControlUnitService {

    private final AudioControlUnitRepository audioControlUnitRepository;
    @Override
    public Page<AudioControlUnit> geAudioControlUnitList(Pageable pageable) {
        return audioControlUnitRepository.findAllBy(pageable);
    }
}
