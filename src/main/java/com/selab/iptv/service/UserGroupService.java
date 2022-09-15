package com.selab.iptv.service;

import com.selab.iptv.model.bean.UserGroupListDTO;
import com.selab.iptv.model.bean.UserGroupUpdateDTO;
import com.selab.iptv.model.entity.UserGroup;
import org.springframework.data.domain.Page;

import java.util.List;


public interface UserGroupService {
    boolean checkName(String name);
    long addGroup(UserGroup userGroup);
    Page<UserGroupListDTO> findALL(Integer pageNo, Integer pageSize, String sortBy);
    UserGroupUpdateDTO getUserGroup(Long id);
    void deleteGroupById(Long id);
    List<Long> getAddedUsers(UserGroupUpdateDTO userGroupUpdateDTO);
    List<Long> getExcludedUsers(UserGroupUpdateDTO userGroupUpdateDTO);
    void updateGroupInfo(UserGroupUpdateDTO userGroupUpdateDTO);
    boolean checkUserGroup(Long id);
}
