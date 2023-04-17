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
public class Mp3ScheduleDTO {

    private List<String> mp3IdList;
    private List<String> terminalGroupIdList;

    private String startDate;
    private String endDate;
    private String description;
    private String name;
    private LocalDateTime registerDate;
    private String isSucceed;
    private String color;
    private String mp3Name;
    private Long id;
    private Long mp3Id;
    private Long terminalGroupId;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;
    private String daysOfWeek;
    private Long terminalGroup;
    private String terminalGroupName;
}
