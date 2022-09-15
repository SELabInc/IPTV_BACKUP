package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TelevisionControlUnitDTO {
    private Long id;
    private String name;

    private String description;

    private String ip;

    private String gateWay;

    private String subNetMask;

    private long groupId;

    private long tvId;

    private LocalDateTime registerDate;

    public TelevisionControlUnitDTO(TelevisionControlUnit tcu) {
        this.id = tcu.getId();
        this.name = tcu.getName();
        this.description = tcu.getDescription();
        this.ip = tcu.getIp();
        this.gateWay = tcu.getGateWay();
        this.subNetMask = tcu.getSubNetMask();
        this.groupId = tcu.getGroup().getId();
        this.tvId = tcu.getTv().getId();
        this.registerDate = tcu.getRegisterDate();
    }
}
