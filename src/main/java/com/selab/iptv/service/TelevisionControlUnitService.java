package com.selab.iptv.service;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TelevisionControlUnitVO;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.bean.UserUpdateDTO;
import com.selab.iptv.model.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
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
    List<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList();
    List<Tv> getAllTvList();
    void update(long id,TelevisionControlUnitDTO pram );
    void removeTelevisionControlUnit(long id);
    void updateGroup(long id, String name ,String description);
    void removeTelevisionControlUnitGroup(long id);

}

