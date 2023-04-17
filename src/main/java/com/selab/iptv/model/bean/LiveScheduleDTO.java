package com.selab.iptv.model.bean;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class LiveScheduleDTO {
    private List<String> streamingIdList;
    private List<String> terminalGroupIdList;

    private String startDate;
    private String endDate;
    private String description;
    private String name;
    private LocalDateTime registerDate;
    private String color;
    private String isSucceed;
    private String streamingName;
    private Long id;
    private Long streamingId;
    private Long terminalGroupId;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;
    private String daysOfWeek;
    private Long terminalGroup;
    private String terminalGroupName;
}
