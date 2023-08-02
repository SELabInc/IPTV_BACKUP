package com.selab.iptv.service;

import com.selab.iptv.model.bean.PointOfContactDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PointOfContactService {
    Page<PointOfContactDTO> getAllBroadCasting(Pageable pageable);
    Page<PointOfContactDTO> getSearchBroadCasting(String searchKeyword, Pageable pageable);
    void add(PointOfContactDTO dto);
    boolean isExist(String name);
    boolean isExistSerialPort(String serialPort);
    Page<PointOfContactDTO> getFindAll(Pageable pageable);
}
