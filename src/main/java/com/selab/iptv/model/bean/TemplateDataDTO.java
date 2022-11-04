package com.selab.iptv.model.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class TemplateDataDTO {

    private List<String> contentLists;
    private List<String> contentSortNumber;

    private List<String> part1Lists;
    private List<String> part2Lists;
    private List<String> part3Lists;
    private String name;
    private String description;
    private String type;
}
