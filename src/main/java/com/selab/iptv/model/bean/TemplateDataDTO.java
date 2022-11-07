package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class TemplateDataDTO {
    private List<String> part1Lists;
    private List<String> part2Lists;
    private List<String> part3Lists;
    private String name;
    private String description;
    private String type;
    private Long id;
    private Instant registerDate;
}
