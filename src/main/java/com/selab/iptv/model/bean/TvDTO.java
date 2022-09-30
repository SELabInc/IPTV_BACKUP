package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TvDTO {

    private Long id;

    private String name;

    private String brand;

    private String modelName;

    private String level;

    private Integer powerOffData;

    private Integer powerOnData;

    private Integer powerReData;

    private Integer channelData;

    private Integer channelReData;

    private Integer inputData;

    private Integer inputReData;

    private Integer volumeData;

    private Integer volumeReData;

    private LocalDateTime registerDate;

}
