package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.RelayServer;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class RelayServerDTO {
    private Long id;
    private String name;
    private String description;
    private String ip;
    private String gateway;
    private String subNetMask;
    private String commandPort;
    private String dataPort;
    private String multicastIP;
    private String multicastPort;
    private String multicastAudioIP;
    private String multicastAudioPort;
    private LocalDateTime registerDate;

    public RelayServerDTO(RelayServer relayServer) {
        id = relayServer.getId();
        name = relayServer.getName();
        description = relayServer.getDescription();
        ip = relayServer.getIp();
        gateway = relayServer.getGateway();
        subNetMask = relayServer.getSubNetMask();
        commandPort = relayServer.getCommandPort();
        dataPort = relayServer.getDataPort();
        multicastIP = relayServer.getMulticastIP();
        multicastPort = relayServer.getMulticastPort();
        multicastAudioIP = relayServer.getMulticastAudioIP();
        multicastAudioPort = relayServer.getMulticastAudioPort();
        registerDate = relayServer.getRegisterDate();
    }
}
