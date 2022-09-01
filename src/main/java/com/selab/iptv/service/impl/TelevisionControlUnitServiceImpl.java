package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.repository.TelevisionControlUnitGroupRepository;
import com.selab.iptv.repository.TelevisionControlUnitRepository;
import com.selab.iptv.service.TelevisionControlUnitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

import static java.time.LocalDateTime.now;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelevisionControlUnitServiceImpl implements TelevisionControlUnitService {

    private final TelevisionControlUnitRepository televisionControlUnitRepository;
    private final TelevisionControlUnitGroupRepository televisionControlUnitGroupRepository;

    @Override
    public Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable) {
        return televisionControlUnitRepository.findAllBy(pageable);
    }

    @Override
    public Page<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList(Pageable pageable) {
        return televisionControlUnitGroupRepository.findAllBy(pageable);
    }

    @Override
    public Optional<TelevisionControlUnit> getTelevisionControlUnit(long id) {
        return televisionControlUnitRepository.findById(id);
    }

    @Override
    public Optional<TelevisionControlUnitGroup> getTelevisionControlUnitGroup(long id) {
        return televisionControlUnitGroupRepository.findById(id);
    }

    @Override
    public void addTelevisionControlUnitData(TelevisionControlUnitDTO pram) {
        TelevisionControlUnit televisionControlUnit = new TelevisionControlUnit().builder()
                .name(pram.getName())
                .description(pram.getDescription())
                .registerDate(now()).build();
        televisionControlUnitRepository.save(televisionControlUnit);
    }

    @Override
    public boolean isExist(String name) {
        return televisionControlUnitRepository.findByName(name).isPresent();
    }

    @Override
    public void addTelevisionControlUnitDataGroup(String name, String description) {
        TelevisionControlUnitGroup group = new TelevisionControlUnitGroup().builder()
                .name(name).description(description).registerDate(Instant.from(now())).build();
        televisionControlUnitGroupRepository.save(group);
    }

    @Override
    public boolean isExistGroup(String name) {
        return televisionControlUnitGroupRepository.findByName(name).isPresent();
    }
}
