package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.Auth;
import com.selab.iptv.model.bean.UserGroupListDTO;
import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.model.entity.UserGroupAuth;
import com.selab.iptv.repository.UserGroupAuthRepository;
import com.selab.iptv.repository.UserGroupRepository;
import com.selab.iptv.service.UserGroupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserGroupServiceImpl implements UserGroupService {

    private final UserGroupRepository userGroupRepository;
    private final UserGroupAuthRepository userGroupAuthRepository;

    @Override
    public boolean checkName(String name) {

        return userGroupRepository.findByName(name).isEmpty() ? true : false;
    }

    @Override
    public long addGroup(UserGroup userGroup) {
        UserGroup newUserGroup = userGroupRepository.save(userGroup);

        UserGroupAuth userGroupAuth = new UserGroupAuth();
        userGroupAuth.setAuth(Auth.ADMIN);
        userGroupAuth.setUserGroup(newUserGroup);

        userGroupAuthRepository.save(userGroupAuth);

        return newUserGroup.getId();
    }

    @Override
    public Page<UserGroupListDTO> findALL(Integer pageNo, Integer pageSize, String sortBy) {

        Pageable paging = PageRequest.of(pageNo, pageSize, Sort.by(sortBy));
        Page<UserGroup> userGroupList = userGroupRepository.findAll(paging);

        return userGroupList.map(userGroup -> new UserGroupListDTO(userGroup));
    }

    @Override
    public long totalCount() {

        return userGroupRepository.count();
    }
}
