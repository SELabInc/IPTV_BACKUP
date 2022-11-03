package com.selab.iptv.model.bean;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TemplateProcessData {

    private Long templateId;
    private String type;
    private Long contentGroupIdPart1;
    private Long contentGroupIdPart2;
    private Long contentGroupIdPart3;


    public TemplateProcessData(Long templateId, Long contentGroupIdPart1,String type) {
        this.templateId = templateId;
        this.contentGroupIdPart1 = contentGroupIdPart1;
        this.type = type;
    }

}
