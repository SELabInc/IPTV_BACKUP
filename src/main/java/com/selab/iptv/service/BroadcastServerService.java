package com.selab.iptv.service;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.entity.BroadcastServer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface BroadcastServerService {
    Page<BroadcastServerDTO> getAllBroadcastServerDTOList(Pageable pageable);
    BroadcastServerDTO getBroadcastServer(Long id);
    void updateBroadcastServerData(Long id,BroadcastServerDTO broadcastServerDTO);
    void delete(Long id);
    boolean isExist(String name);
    void addData(BroadcastServerDTO broadcastServerDTO);
    Optional<BroadcastServer> getBroadcastServer(long id);
}
