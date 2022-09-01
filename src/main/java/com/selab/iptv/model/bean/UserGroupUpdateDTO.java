package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.UserGroup;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
public class UserGroupUpdateDTO {

    private Long id;
    private String name;
    private String description;
    private String registerDate;
    private List<UserForGroupDTO> userList;
    private List<Long> newUserList;

    public UserGroupUpdateDTO(UserGroup userGroup) {
        this.id = userGroup.getId();
        this.name = userGroup.getName();
        this.description = userGroup.getDescription();
        this.userList = userGroup.getUserList().stream().map(user -> new UserForGroupDTO(user)).collect(Collectors.toList());
    }
}
