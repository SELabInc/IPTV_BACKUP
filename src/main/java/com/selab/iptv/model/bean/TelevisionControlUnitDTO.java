package com.selab.iptv.model.bean;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TelevisionControlUnitDTO {

    private String name;

    private String description;

    private String ip;

    private String gateway;

    private String subNetMask;

    private long groupId;

    private long tvId;

    private LocalDateTime registerDate;
}
