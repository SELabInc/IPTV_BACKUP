package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.Schedule;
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
    private LocalDateTime registerDate;

    private Long id;
    private Long templateListId;
    private Long terminalGroupId;
    private LocalDateTime startDateEntityData;
    private LocalDateTime endDateEntityData;
}
