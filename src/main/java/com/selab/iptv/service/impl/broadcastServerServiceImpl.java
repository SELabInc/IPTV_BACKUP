package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.entity.BroadcastServer;
import com.selab.iptv.repository.BroadcastServerRepository;
import com.selab.iptv.service.BroadcastServerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class broadcastServerServiceImpl implements BroadcastServerService {
    private final BroadcastServerRepository broadcastServerRepository;
    @Override
    public Page<BroadcastServerDTO> getAllBroadcastServerDTOList(Pageable pageable) {
        return broadcastServerRepository.findAll(pageable).map(broadcastServer -> new BroadcastServerDTO(broadcastServer));
    }

    @Override
    public BroadcastServerDTO getBroadcastServer(Long id) {
        BroadcastServer broadcastServer = broadcastServerRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("server(id: %s) not exist", id))
        );
        return new BroadcastServerDTO(broadcastServer);
    }

    @Override
    @Transactional
    public void updateBroadcastServerData(Long id,BroadcastServerDTO dto) {
        Optional<BroadcastServer> broadcastServerOptional = broadcastServerRepository.findById(id);
        if(broadcastServerOptional.isPresent()){
            BroadcastServer broadcastServer = broadcastServerOptional.get();
            broadcastServer.setDescription(dto.getDescription());
            broadcastServer.setIp(dto.getIp());
            broadcastServer.setGateway(dto.getGateway());
            broadcastServer.setSubNetMask(dto.getSubNetMask());
            broadcastServer.setManagementServerPort(dto.getManagementServerPort());
            broadcastServer.setCommandPort(dto.getCommandPort());
            broadcastServer.setDataPort(dto.getDataPort());
            broadcastServer.setRegisterDate(LocalDateTime.now());
        }else{
            log.error(String.format(" update fail: broadcastServer(id:%s) not found", id));
        }
    }

    @Override
    public void delete(Long id) {
        broadcastServerRepository.deleteById(id);
    }

    @Override
    public boolean isExist(String name) {
        return broadcastServerRepository.findByName(name).isPresent();
    }

    @Override
    public void addData(BroadcastServerDTO broadcastServerDTO) {
        BroadcastServer broadcastServer = DTOToEntity(broadcastServerDTO);
        broadcastServer.setRegisterDate(LocalDateTime.now());
        broadcastServerRepository.save(broadcastServer);
    }

    @Override
    public Optional<BroadcastServer> getBroadcastServer(long id) {
        return broadcastServerRepository.findById(id);
    }

    BroadcastServer DTOToEntity(BroadcastServerDTO dto) {
        BroadcastServer broadcastServer = new BroadcastServer().builder()
                .name(dto.getName()).description(dto.getDescription()).ip(dto.getIp()).gateway(dto.getGateway())
                .subNetMask(dto.getSubNetMask()).managementServerPort(dto.getManagementServerPort()).commandPort(dto.getCommandPort())
                .dataPort(dto.getDataPort()).build();
        return broadcastServer;
    }
}
