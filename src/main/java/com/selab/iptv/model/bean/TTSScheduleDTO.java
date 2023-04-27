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
public class TTSScheduleDTO {

    private Long id;
    private List<String> ttsList;
    private List<String> terminalGroupIdList;
    private List<String> terminalGroupName;

    private String startDate;
    private String endDate;
    private String description;
    private String name;
    private String isSucceed;
    private LocalDateTime registerDate;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;
    private Long ttsId;
    private String ttsName;
    private String color;
    private String daysOfWeek;
}
