package com.selab.iptv.service;

import com.selab.iptv.model.bean.PointOfContactDTO;
import com.selab.iptv.model.entity.PointOfContact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PointOfContactService {
    Page<PointOfContactDTO> getAllBroadCasting(Pageable pageable);
    Page<PointOfContactDTO> getSearchBroadCasting(String searchKeyword, Pageable pageable);
    void add(PointOfContactDTO dto);
    boolean isExist(String name);
    boolean isExistSerialPort(String serialPort);
    Page<PointOfContactDTO> getFindAll(Pageable pageable);
    void update(Long id, PointOfContactDTO dto);
    void delete(String pointOfContactName);
    PointOfContactDTO getId(Long id);
    List<PointOfContact> getPointOfContactName(String pointOfContactName);
}
