package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.UserGroup;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
public class UserGroupListDTO {

    private Long id;
    private String name;
    private String description;
    private int userCount;
    private String registerDate;

    public UserGroupListDTO(UserGroup userGroup) {
        this.id = userGroup.getId();
        this.name = userGroup.getName();
        this.description = userGroup.getDescription();
        if(userGroup.getUserList() != null) {
            this.userCount = userGroup.getUserList().size();
        } else {
            this.userCount = 0;
        }
        this.registerDate = userGroup.getRegisterDate().format((DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    }
}
