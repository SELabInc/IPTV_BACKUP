package com.selab.iptv.service;

import com.selab.iptv.model.bean.RelayServerDTO;
import com.selab.iptv.model.entity.RelayServer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RelayServerService {

    Page<RelayServerDTO> getAllRelayServerDTOList(Pageable pageable);
    RelayServerDTO getRelayServer(Long id);
    void updateData(Long id, RelayServerDTO dto);
    void delete(Long id);
    boolean isExist(String name);
    void addData(RelayServerDTO dto);
    Optional<RelayServer> getRelayServer(long id);
}
