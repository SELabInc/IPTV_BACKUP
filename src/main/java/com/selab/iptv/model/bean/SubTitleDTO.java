package com.selab.iptv.model.bean;


import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;


@Data
@Builder
public class SubTitleDTO {

    private Long id;

    private String name;

    private String description;

    private LocalDateTime registerDate;

}
