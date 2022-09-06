package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TelevisionControlUnitVO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.TelevisionControlUnitGroupRepository;
import com.selab.iptv.repository.TelevisionControlUnitRepository;
import com.selab.iptv.repository.TvRepository;
import com.selab.iptv.service.TelevisionControlUnitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelevisionControlUnitServiceImpl implements TelevisionControlUnitService {

    private final TelevisionControlUnitRepository televisionControlUnitRepository;
    private final TelevisionControlUnitGroupRepository televisionControlUnitGroupRepository;
    private final TvRepository tvrepository;

    @Override
    public Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable) {
        Page<TelevisionControlUnit> tcu = televisionControlUnitRepository.findAllBy(pageable);
        return tcu;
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
        Optional<TelevisionControlUnitGroup> tcuGroup = televisionControlUnitGroupRepository.findById(pram.getGroupId());
        Optional<Tv> tv = tvrepository.findById(pram.getTvId());
        TelevisionControlUnit televisionControlUnit = new TelevisionControlUnit().builder()
                .tv(tv.get())
                .group(tcuGroup.get())
                .name(pram.getName())
                .group(tcuGroup.get())
                .description(pram.getDescription())
                .registerDate(now()).build();
        televisionControlUnitRepository.save(televisionControlUnit);
    }

    @Override
    public boolean isExist(String name) {
        return televisionControlUnitRepository.findByName(name).isPresent();
    }

    @Override
    public void update(long id, TelevisionControlUnitDTO pram) {
        Optional<TelevisionControlUnit> tcuOptional = televisionControlUnitRepository.findById(id);
        if(tcuOptional.isPresent()){
            TelevisionControlUnit tcu = tcuOptional.get();
            Optional<TelevisionControlUnitGroup> tcuGroup = televisionControlUnitGroupRepository.findById(pram.getGroupId());
            Optional<Tv> tv = tvrepository.findById(pram.getTvId());
            tcu.setName(pram.getName());
            tcu.setDescription(pram.getDescription());
            tcu.setIp(pram.getIp());
            tcu.setGateway(pram.getGateway());
            tcu.setSubNetMask(pram.getSubNetMask());
            tcu.setGroup(tcuGroup.get());
            tcu.setTv(tv.get());
            televisionControlUnitRepository.save(tcu);
        }
    }

    @Override
    public void removeTelevisionControlUnit(long id) {
        televisionControlUnitRepository.deleteById(id);
    }

    @Override
    public void updateGroup(long id, String name, String description) {
        Optional<TelevisionControlUnitGroup> tcuGroupOptional = televisionControlUnitGroupRepository.findById(id);
        if(tcuGroupOptional.isPresent()){
            TelevisionControlUnitGroup tcuGroup = tcuGroupOptional.get();
            tcuGroup.setName(name);
            tcuGroup.setDescription(description);
            televisionControlUnitGroupRepository.save(tcuGroup);
        }
    }

    @Override
    public void removeTelevisionControlUnitGroup(long id) {
        televisionControlUnitGroupRepository.deleteById(id);
    }

    @Override
    public void addTelevisionControlUnitDataGroup(String name, String description) {
        TelevisionControlUnitGroup group = new TelevisionControlUnitGroup().builder()
                .name(name).description(description).registerDate(now()).build();
        televisionControlUnitGroupRepository.save(group);
    }

    @Override
    public boolean isExistGroup(String name) {
        return televisionControlUnitGroupRepository.findByName(name).isPresent();
    }

    @Override
    public List<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList() {
        return televisionControlUnitGroupRepository.findAll();
    }

    @Override
    public List<Tv> getAllTvList() {
        return tvrepository.findAll();
    }


}
