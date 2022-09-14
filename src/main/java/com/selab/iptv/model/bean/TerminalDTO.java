package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.Terminal;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TerminalDTO {
    private Long id;
    private String name;
    private String ip;
    private String gateway;
    private String subNetMask;
    private String mac;
    private String description;
    private LocalDateTime registerDate;
    private long mainServerId;
    private long destServerId;
    private long relayServerId;

    private long tcuId;
    private long acuId;
    private long terminalGroupId;
    private long status;

    public TerminalDTO(Terminal terminal) {
        this.id = terminal.getId();
        this.name = terminal.getName();
        this.ip = terminal.getIp();
        this.gateway = terminal.getGateway();
        this.subNetMask = terminal.getSubNetMask();
        this.mac = terminal.getMac();
        this.description = terminal.getDescription();
        this.registerDate = terminal.getRegisterDate();
        this.mainServerId = terminal.getMainServerId();
        this.destServerId = terminal.getDestServerId();
        this.relayServerId = terminal.getRelayServerId();
//        this.tcuId = terminal.getTerminalGroup().getId();
        this.acuId = terminal.getAudioControlUnit().getId();
        this.terminalGroupId = terminal.getTerminalGroup().getId();
        this.status = terminal.getStatus();
    }
}
