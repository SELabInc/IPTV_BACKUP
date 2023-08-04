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
    private String gateWay;
    private String subNetMask;
    private String mac;
    private String description;
    private LocalDateTime registerDate;
    private Long mainServerId;
    private Long destServerId;
    private Long relayServerId;
    private String tvOutput;
    private Integer tvVolume;
    private String serialPort;
    private Long tcuId;
    private Long acuId;
    private Long terminalGroupId;
    private Long status;

    public TerminalDTO(Terminal terminal) {
        this.id = terminal.getId();
        this.name = terminal.getName();
        this.ip = terminal.getIp();
        this.gateWay = terminal.getGateWay();
        this.subNetMask = terminal.getSubNetMask();
        this.mac = terminal.getMac();
        this.description = terminal.getDescription();
        this.registerDate = terminal.getRegisterDate();
        this.mainServerId = terminal.getMainServerId();
        this.destServerId = terminal.getDestServerId();
        this.relayServerId = terminal.getRelayServerId();
//        this.tcuId = terminal.getTerminalGroup().getId();
        this.acuId = terminal.getAudioControlUnit().getId();
        this.tvOutput = terminal.getTvOutput();
        this.tvVolume = terminal.getTvVolume();
        this.serialPort = terminal.getSerialPort();
        this.terminalGroupId = terminal.getTerminalGroup().getId();
        this.status = terminal.getStatus();
    }
}
