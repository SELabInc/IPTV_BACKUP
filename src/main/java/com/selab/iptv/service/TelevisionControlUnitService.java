package com.selab.iptv.service;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TelevisionControlUnitService {

    Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable);

    Page<TelevisionControlUnitGroupDTO> getAllTelevisionControlUnitGroupList(Pageable pageable);
    Optional<TelevisionControlUnit> getTelevisionControlUnit(long id);
    Optional<TelevisionControlUnitGroup> getTelevisionControlUnitGroup(long id);
    void addTelevisionControlUnitData(TelevisionControlUnitDTO pram);
    boolean isExist(String name);
    long addTelevisionControlUnitDataGroup(TelevisionControlUnitGroupDTO dto);
    boolean isExistGroup(String name);
    List<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList();
    List<Tv> getAllTvList();
    void update(long id,TelevisionControlUnitDTO pram );
    void removeTelevisionControlUnit(long id);
    void updateGroup(long id, String name ,String description);
    void removeTelevisionControlUnitGroup(long id);
    List<TelevisionControlUnitDTO> getAllTcuList(long id);
    void updateGroup(Long id, List<Long> addedData, List<Long> excludedData);
    void updateDeletedGroup(List<Long> Ids);
    List<Long> getAddedData(UpdateTelevisionControlUnitGroupDTO updateTcuDto);
    List<Long> getExcludedData(UpdateTelevisionControlUnitGroupDTO updateTcuDto);
    void updateGroupInfo(UpdateTelevisionControlUnitGroupDTO updateTcuDto);
    void deleteGroupById(Long id);
    List<TelevisionControlUnit> getAllTelevisionControlUnitList();
    void setGroup(List<Long> terminalList, Long groupId);
    Page<TelevisionControlUnit> getTelevisionSearchList(String searchKeyword, Pageable pageable);
    Page<TelevisionControlUnitGroupDTO> getTelevisionGroupSearchList(String searchKeyword, Pageable pageable);
}

