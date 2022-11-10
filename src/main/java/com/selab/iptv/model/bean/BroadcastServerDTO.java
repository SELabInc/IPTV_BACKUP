package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.BroadcastServer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BroadcastServerDTO {

    private Long id;
    private String name;
    private String description;
    private String ip;
    private String gateway;
    private String SubNetMask;
    private String managementServerPort;
    private String commandPort;
    private String dataPort;
    private LocalDateTime registerDate;

    public BroadcastServerDTO(BroadcastServer broadcastServer) {
        this.id = broadcastServer.getId();
        this.name = broadcastServer.getName();
        this.description = broadcastServer.getDescription();
        this.ip = broadcastServer.getIp();
        this.gateway = broadcastServer.getGateway();
        this.SubNetMask = broadcastServer.getSubNetMask();
        this.managementServerPort = broadcastServer.getManagementServerPort();
        this.commandPort = broadcastServer.getCommandPort();
        this.dataPort = broadcastServer.getDataPort();
        this.registerDate = broadcastServer.getRegisterDate();
    }
}
