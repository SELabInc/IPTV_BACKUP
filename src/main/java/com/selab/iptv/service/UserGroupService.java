package com.selab.iptv.service;

import com.selab.iptv.model.bean.UserGroupListDTO;
import com.selab.iptv.model.entity.UserGroup;
import org.springframework.data.domain.Page;


public interface UserGroupService {
    boolean checkName(String name);
    long addGroup(UserGroup userGroup);
    Page<UserGroupListDTO> findALL(Integer pageNo, Integer pageSize, String sortBy);
    long totalCount();
}
