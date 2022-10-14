package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Builder
@Data
public class TtsDTO {

    private Long id;

    private String name;

    private String description;

    private LocalDateTime registerDate;

}