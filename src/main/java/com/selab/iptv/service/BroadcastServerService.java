package com.selab.iptv.service;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.entity.BroadcastServer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface BroadcastServerService {
    void updateBroadcastServerData(Long id,BroadcastServerDTO broadcastServerDTO);
    void delete(Long id);
    void addData(BroadcastServerDTO broadcastServerDTO);
    Optional<BroadcastServer> getBroadcastServer(Long id);
    BroadcastServerDTO getServerData();
}
