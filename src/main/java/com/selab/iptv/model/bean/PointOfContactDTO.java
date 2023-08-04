package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.TerminalGroupForPointOfContact;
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
public class PointOfContactDTO {
    private List<String> terminalGroupList;
    private List<String> mp3List;
    private List<String> templateList;
    private List<String> ttsList;
    private List<String> streamingList;
    private List<String> terminalGroupName;
    private Long templateId;
    private String templateName;
    private Long ttsId;
    private String ttsName;
    private Long mp3Id;
    private String mp3Name;
    private Long streamingId;
    private String streamingName;
    private Long terminalGroupForPointOfContactId;
    private Long id;
    private TerminalGroupForPointOfContact terminalGroupForPointOfContact;
    private LocalDateTime registerDate;
    private String serialPort;
    private String pointOfContactName;
    private Long terminalGroupId;
}
