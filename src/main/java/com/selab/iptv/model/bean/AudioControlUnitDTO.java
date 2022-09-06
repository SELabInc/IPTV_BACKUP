package com.selab.iptv.model.bean;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AudioControlUnitDTO {

    private String name;

    private String description;

    private String portName;

    private Integer baudRate;

    private Integer dataBit;

    private Integer parityBit;

    private Integer stopBit;
}
