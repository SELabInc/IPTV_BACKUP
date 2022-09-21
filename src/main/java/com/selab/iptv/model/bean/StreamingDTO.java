package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;


@Builder
@Data
public class StreamingDTO {

    private Long id;

    private String name;

    private String description;

    private Instant registerDate;
}
