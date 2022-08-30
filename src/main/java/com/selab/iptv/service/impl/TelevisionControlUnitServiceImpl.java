package com.selab.iptv.service.impl;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.repository.TelevisionControlUnitRepository;
import com.selab.iptv.service.TelevisionControlUnitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelevisionControlUnitServiceImpl implements TelevisionControlUnitService {

    private final TelevisionControlUnitRepository televisionControlUnitRepository;

    @Override
    public Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable) {
        return televisionControlUnitRepository.findAllBy(pageable);
    }
}
