package com.selab.iptv.model.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleDTO {

    private List<String> templateIdList;
    private List<String> terminalGroupIdList;
    private String startDate;
    private String endDate;
    private String description;
    private String name;
    private String color;
    private LocalDateTime registerDate;
    private String isSucceed;

    private Long id;
    private Long templateListId;
    private Long terminalGroupId;
    private Long terminalGroup;
    private String terminalGroupName;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;
    private Long type;
    private String daysOfWeek;
}
