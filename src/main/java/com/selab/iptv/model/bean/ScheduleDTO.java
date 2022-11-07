package com.selab.iptv.model.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ScheduleDTO {

    private List<String> templateIdList;
    private List<String> terminalGroupIdList;
    private String startDate;
    private String endDate;
    private String description;
    private String name;

}
