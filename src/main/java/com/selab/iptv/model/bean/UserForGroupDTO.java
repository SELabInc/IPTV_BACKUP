package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserForGroupDTO {

    private Long id;
    private String username;
    private String name;
    private String contact;

    public UserForGroupDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.name = user.getName();
        this.contact = user.getContact();
    }
}
