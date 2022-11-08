package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.SystemServerDTO;
import com.selab.iptv.service.SystemServerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SystemServerImpl implements SystemServerService {
    @Override
    public boolean isExist(String name) {
        return false;
    }

    @Override
    public void addSystemServer(SystemServerDTO systemServerDTO) {

    }

    @Override
    public Page<SystemServerDTO> getSystemServerDTO(Pageable pageable) {
        return null;
    }
}
