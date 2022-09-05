package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TelevisionControlUnitVO {

    private Long id;
    private String name;
    private String description;
    private String ip;
    private String gateway;
    private String subNetMask;
    private Long groupId;
    private Long tvId;
    private LocalDateTime registerDate;

    public TelevisionControlUnitVO(TelevisionControlUnit tcu) {
        this.id = tcu.getId();
        this.name = tcu.getName();
        this.description = tcu.getDescription();
        this.gateway = tcu.getGateway();
        this.ip = tcu.getIp();
        this.subNetMask = tcu.getSubNetMask();
        this.groupId = tcu.getGroup().getId();
        this.tvId = tcu.getTv().getId();
        this.registerDate = tcu.getRegisterDate();
    }
}
