package com.selab.iptv.service;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BroadcastServerService {
    Page<BroadcastServerDTO> getAllBroadcastServerDTOList(Pageable pageable);
    BroadcastServerDTO getBroadcastServer(Long id);
    void updateBroadcastServerData(BroadcastServerDTO broadcastServerDTO);
    void delete(Long id);
    boolean isExist(String name);
    void addData(BroadcastServerDTO broadcastServerDTO);
}
