package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@Builder
public class ScheduleDTO {

    private Long templateId;
    private Long terminalGroupId;
    private Instant startDate;
    private Instant endDate;
    private String description;
    private String name;

    public ScheduleDTO(Long templateId, Long terminalGroupId, Instant startDate, Instant endDate, String description, String name) {
        this.templateId = templateId;
        this.terminalGroupId = terminalGroupId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.name = name;
    }
}
