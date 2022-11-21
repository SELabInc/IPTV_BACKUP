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
public class LiveScheduleDTO {

    private List<String> StreamingIdList;
    private List<String> terminalGroupIdList;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String description;
    private String name;
    private LocalDateTime registerDate;

    private Long id;
    private Long streamingId;
    private Long terminalGroupId;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;

}
