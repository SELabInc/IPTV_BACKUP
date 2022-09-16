package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.TerminalGroup;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class TerminalGroupDTO {
    private Long id;
    private String name;
    private String description;
    private LocalDateTime registerDate;
    private int groupCount;

    private List<Long> terminalList;

    public TerminalGroupDTO(TerminalGroup group) {
        this.id = group.getId();
        this.name = group.getName();
        this.description = group.getDescription();
        this.registerDate = group.getRegisterDate();
        if (!group.getTerminalList().isEmpty()) {
            this.groupCount = group.getTerminalList().size();
        } else {
            this.groupCount = 0;
        }
    }
}
