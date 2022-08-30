package com.selab.iptv.service;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.model.entity.Terminal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TelevisionControlUnitService {

    Page<TelevisionControlUnit> getAllTelevisionControlUnitList(Pageable pageable);
    Page<TelevisionControlUnitGroup> getAllTelevisionControlUnitGroupList(Pageable pageable);

}

