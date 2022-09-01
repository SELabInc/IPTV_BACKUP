package com.selab.iptv.service;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TelevisionControlUnitService {

    Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable);
    Page<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList(Pageable pageable);
    Optional<TelevisionControlUnit> getTelevisionControlUnit(long id);
    Optional<TelevisionControlUnitGroup> getTelevisionControlUnitGroup(long id);
    void addTelevisionControlUnitData(TelevisionControlUnitDTO pram);
    boolean isExist(String name);
    void addTelevisionControlUnitDataGroup(String name, String description);
    boolean isExistGroup(String name);

}

