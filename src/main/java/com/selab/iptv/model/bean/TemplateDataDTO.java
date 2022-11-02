package com.selab.iptv.model.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class TemplateDataDTO {

    private List<Integer> contentLists;
    private List<Integer> contentSortNumber;
    private String type;
    private String part;
    
}
