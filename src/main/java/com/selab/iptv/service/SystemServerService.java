package com.selab.iptv.service;

import com.selab.iptv.model.bean.SystemServerDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SystemServerService {

    boolean isExist(String name);
    void addSystemServer(SystemServerDTO systemServerDTO);
    Page<SystemServerDTO> getSystemServerDTO(Pageable pageable);

}
