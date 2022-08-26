package com.selab.iptv.model.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserForGroupDTO {

    private Long id;
    private String username;
    private String name;
    private String contact;
}
