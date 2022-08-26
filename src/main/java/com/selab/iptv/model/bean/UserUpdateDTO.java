package com.selab.iptv.model.bean;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class UserUpdateDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String contact;

    @NotBlank
    private String groupName;

    private String description;

}
