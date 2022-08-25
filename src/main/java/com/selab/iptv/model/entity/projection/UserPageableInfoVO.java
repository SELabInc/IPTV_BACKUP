package com.selab.iptv.model.entity.projection;

import org.springframework.beans.factory.annotation.Value;

public interface UserPageableInfoVO {

    long getId();

    String getUsername();

    String getName();

    String getApproval();

    String getDescription();

    String getContact();

    boolean isEnabled();

    @Value("#{target.userGroup.name}")
    String getGroupName();

}
