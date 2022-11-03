package com.selab.iptv.model.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class TemplateDataDTO {

    private List<String> contentLists;
    private List<String> contentSortNumber;
    private String type;
    private String part;
    
}
