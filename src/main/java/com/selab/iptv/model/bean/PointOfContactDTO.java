package com.selab.iptv.model.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PointOfContactDTO {

    private List<String> terminalGroupList;
    private List<String> mp3IdList;
    private List<String> templateIdList;
    private List<String> ttsList;
    private List<String> streamingIdList;
    private List<String> terminalGroupName;

    private Long templateId;
    private Long ttsId;
    private Long mp3Id;
    private Long StreamingId;
    private Long id;
    private String ttsName;
    private String fileName;
    private String registerDate;
    private String expirationDate;
    private String color;
    private String pointOfContactName;

}
