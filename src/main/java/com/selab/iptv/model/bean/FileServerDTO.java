package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.FileServer;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FileServerDTO {
    private Long id;
    private String name;
    private String description;
    private String ip;
    private String gateway;
    private String subNetMask;
    private String commandPort;
    private String dataPort;
    private LocalDateTime registerDate;

    public FileServerDTO(FileServer fileServer) {
        id = fileServer.getId();
        name = fileServer.getName();
        description = fileServer.getDescription();
        ip = fileServer.getIp();
        gateway = fileServer.getGateway();
        subNetMask = fileServer.getSubNetMask();
        commandPort = fileServer.getCommandPort();
        dataPort = fileServer.getDataPort();
        registerDate = fileServer.getRegisterDate();
    }
}
