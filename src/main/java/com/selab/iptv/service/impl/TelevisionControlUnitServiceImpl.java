package com.selab.iptv.service.impl;

import com.selab.iptv.exception.UserGroupNotFoundException;
import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TelevisionControlUnitGroupDTO;
import com.selab.iptv.model.bean.UpdateTelevisionControlUnitGroupDTO;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.model.entity.Tv;
import com.selab.iptv.repository.TelevisionControlUnitGroupRepository;
import com.selab.iptv.repository.TelevisionControlUnitRepository;
import com.selab.iptv.repository.TvRepository;
import com.selab.iptv.service.TelevisionControlUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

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
    public Page<TelevisionControlUnitGroupDTO> getAllTelevisionControlUnitGroupList(Pageable pageable) {
        Page<TelevisionControlUnitGroup> groupList = televisionControlUnitGroupRepository.findAllBy(pageable);
        return groupList.map(group -> new TelevisionControlUnitGroupDTO(group));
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
                .gateWay(pram.getGateWay()).ip(pram.getIp()).subNetMask(pram.getSubNetMask()).tv(tv.get())
                .group(tcuGroup.get()).name(pram.getName()).group(tcuGroup.get()).description(pram.getDescription()).registerDate(now()).build();
        televisionControlUnitRepository.save(televisionControlUnit);
    }

    @Override
    public List<TelevisionControlUnitDTO> getAllTcuList(long id) {
        List<TelevisionControlUnit> TcuList = televisionControlUnitRepository.findByGroupId(id);
        return TcuList.stream().map(tcu -> new TelevisionControlUnitDTO(tcu)).collect(Collectors.toList());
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
            tcu.setDescription(pram.getDescription());
            tcu.setIp(pram.getIp());
            tcu.setGateWay(pram.getGateWay());
            tcu.setSubNetMask(pram.getSubNetMask());
            tcu.setGroup(tcuGroup.get());
            tcu.setTv(tv.get());
            tcu.setRegisterDate(now());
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
            tcuGroup.setDescription(description);
            televisionControlUnitGroupRepository.save(tcuGroup);
        }
    }

    @Override
    public void removeTelevisionControlUnitGroup(long id) {
        televisionControlUnitGroupRepository.deleteById(id);
    }

    @Override
    public long addTelevisionControlUnitDataGroup(TelevisionControlUnitGroupDTO dto) {
        TelevisionControlUnitGroup group = new TelevisionControlUnitGroup().builder()
                .name(dto.getName()).description(dto.getDescription()).registerDate(now()).build();
        Long newGroupId = televisionControlUnitGroupRepository.save(group).getId();
        return newGroupId;
    }

    @Override
    public void setGroup(List<Long> terminalList, Long groupId) {
        if(!terminalList.isEmpty()){
            terminalList.stream().forEach(tcuId-> televisionControlUnitRepository.updateTcuGroup(groupId,tcuId));
        }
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

    @Override
    public List<TelevisionControlUnit> getAllTelevisionControlUnitList() {
        return televisionControlUnitRepository.findAll();
    }





    @Override
    public void updateGroup(Long id, List<Long> addedData, List<Long> excludedData) {
        LocalDateTime now = now();
        TelevisionControlUnitGroup newTCUGroup = new TelevisionControlUnitGroup();
        newTCUGroup.setId(id);

        TelevisionControlUnitGroup noneTCUGroup = new TelevisionControlUnitGroup();
        noneTCUGroup.setId(1L);

        addedData.stream().forEach(tcuId ->
                televisionControlUnitRepository.updateTcuGroup(newTCUGroup.getId(), tcuId)
        );

        excludedData.stream().forEach(tcuId ->
                televisionControlUnitRepository.updateTcuGroup(noneTCUGroup.getId(), tcuId)
        );
    }

    @Override
    public void updateDeletedGroup(List<Long> Ids) {

        Ids.forEach(id -> televisionControlUnitRepository.updateTcuGroup(1L, id));
    }

    @Override
    public List<Long> getAddedData(UpdateTelevisionControlUnitGroupDTO updateTcuDto) {
        List<Long> exData = televisionControlUnitGroupRepository.findById(updateTcuDto.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("Group not found")).getTelevisionControlUnits()
                .stream().map(TelevisionControlUnit::getId).collect(Collectors.toList());

        List<Long> added = new ArrayList<>();

        updateTcuDto.getNewGroupList().forEach(newTcu -> {
            if(!exData.contains(newTcu)) {
                added.add(newTcu);
            }
        });

        return added;
    }

    @Override
    public List<Long> getExcludedData(UpdateTelevisionControlUnitGroupDTO updateTcuDto) {
        List<Long> exData = televisionControlUnitGroupRepository.findById(updateTcuDto.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("Group not found")).getTelevisionControlUnits()
                .stream().map(TelevisionControlUnit::getId).collect(Collectors.toList());
        List<Long> excluded = new ArrayList<>();
        exData.forEach(exTcu -> {
            if(!updateTcuDto.getNewGroupList().contains(exTcu)) {
                excluded.add(exTcu);
            }
        });
        return excluded;
    }

    @Override
    @Transactional
    public void updateGroupInfo(UpdateTelevisionControlUnitGroupDTO updateTcuDto) {
        LocalDateTime now = now();
        if(updateTcuDto.getDescription() != televisionControlUnitGroupRepository.findById(updateTcuDto.getId()).orElseThrow().getDescription()){
            televisionControlUnitGroupRepository.updateDescription(updateTcuDto.getDescription(),updateTcuDto.getId(),now);
        }
    }

    @Override
    public void deleteGroupById(Long id) {
        televisionControlUnitGroupRepository.deleteById(id);
    }

    @Override
    public Page<TelevisionControlUnit> getTelevisionSearchList(String searchKeyword, Pageable pageable) {
        return televisionControlUnitRepository.findByNameContaining(searchKeyword, pageable);
    }

    @Override
    public Page<TelevisionControlUnitGroupDTO> getTelevisionGroupSearchList(String searchKeyword, Pageable pageable) {
        return televisionControlUnitGroupRepository.findByNameContaining(searchKeyword, pageable);
    }
}
