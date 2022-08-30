package com.selab.iptv.model.bean;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class TerminalDTO {

    @NotBlank
    private String name;

    private String ip;

    private String gateway;

    private String subNetMask;

    private String mac;

    private String description;

    private Integer mainServerId;

    private Integer destServerId;

    private Integer relayServerId;

    private Integer tcuGroupId;

    private Integer acuId;

    private Integer status;
}
