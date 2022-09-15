package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelevisionControlUnitGroupDTO {

    private Long id;

    private String name;

    private String description;
    private LocalDateTime registerDate;

    private int groupCount;
    private List<Long> televisionControlUnitList;

    public TelevisionControlUnitGroupDTO(TelevisionControlUnitGroup group) {
        this.id = group.getId();
        this.name = group.getName();
        this.description = group.getDescription();
        this.registerDate = group.getRegisterDate();
        if(!group.getTelevisionControlUnits().isEmpty()){
            this.groupCount = group.getTelevisionControlUnits().size();
        }else {
            this.groupCount =0;
        }
    }
}
