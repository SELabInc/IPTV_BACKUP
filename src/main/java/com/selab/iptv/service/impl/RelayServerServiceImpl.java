package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.RelayServerDTO;
import com.selab.iptv.model.entity.BroadcastServer;
import com.selab.iptv.model.entity.RelayServer;
import com.selab.iptv.repository.RelayServerRepository;
import com.selab.iptv.service.RelayServerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RelayServerServiceImpl implements RelayServerService {
    private final RelayServerRepository relayServerRepository;

    @Override
    @Transactional
    public void updateData(Long id, RelayServerDTO dto) {
        Optional<RelayServer> relayServerOptional = relayServerRepository.findById(id);
        if(relayServerOptional.isPresent()){
            RelayServer relayServer = relayServerOptional.get();
            relayServer.setName(dto.getName());
            relayServer.setDataPort(dto.getDataPort());
            relayServer.setGateway(dto.getGateway());
            relayServer.setIp(dto.getIp());
            relayServer.setCommandPort(dto.getCommandPort());
            relayServer.setDataPort(dto.getDataPort());
            relayServer.setMulticastIP(dto.getMulticastIP());
            relayServer.setMulticastPort(dto.getMulticastPort());
            relayServer.setSubNetMask(dto.getSubNetMask());
            relayServer.setRegisterDate(LocalDateTime.now());
            relayServer.setDescription(dto.getDescription());
        }else{
            log.error(String.format(" update fail: relayServer(id:%s) not found", id));
        }
    }

    @Override
    public void delete(Long id) {
        relayServerRepository.deleteById(id);
    }

    @Override
    public void addData(RelayServerDTO dto) {
        RelayServer relayServer = DTOToEntity(dto);
        relayServer.setRegisterDate(LocalDateTime.now());
        relayServerRepository.save(relayServer);
    }

    @Override
    public Optional<RelayServer> getRelayServer(Long id) {
        return relayServerRepository.findById(id);
    }

    @Override
    public RelayServerDTO getRelayServerData() {
        if (!relayServerRepository.findAll().isEmpty()) {
            RelayServer relayServer = relayServerRepository.findAll().get(0);
            return new RelayServerDTO(relayServer);
        }
        return new RelayServerDTO();
    }

    RelayServer DTOToEntity(RelayServerDTO dto) {
        RelayServer relayServer = new RelayServer().builder()
                .name(dto.getName()).description(dto.getDescription()).ip(dto.getIp()).gateway(dto.getGateway()).commandPort(dto.getCommandPort())
                .subNetMask(dto.getSubNetMask()).multicastIP(dto.getMulticastIP()).multicastPort(dto.getMulticastPort())
                .dataPort(dto.getDataPort()).multicastAudioPort(dto.getMulticastAudioPort()).multicastAudioIP(dto.getMulticastAudioIP()).build();
        return relayServer;
    }
}
