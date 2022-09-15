package com.selab.iptv.service.impl;

import com.selab.iptv.exception.UserGroupNotFoundException;
import com.selab.iptv.model.bean.Auth;
import com.selab.iptv.model.bean.UserGroupListDTO;
import com.selab.iptv.model.bean.UserGroupUpdateDTO;
import com.selab.iptv.model.entity.User;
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
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    public UserGroupUpdateDTO getUserGroup(Long id) {
        return new UserGroupUpdateDTO(userGroupRepository.findById(id).orElseThrow(() -> new UserGroupNotFoundException("UserGroup Not Found")));
    }

    @Override
    @Transactional
    public void deleteGroupById(Long id) {
        userGroupAuthRepository.deleteByUserGroupId(id);
        userGroupRepository.deleteById(id);
    }

    @Override
    public List<Long> getAddedUsers(UserGroupUpdateDTO userGroupUpdateDTO) {

        List<Long> exUsers = userGroupRepository.findById(userGroupUpdateDTO.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("UserGroup Not Found")).getUserList()
                .stream().map(User::getId).collect(Collectors.toList());

        List<Long> added = new ArrayList<>();

        userGroupUpdateDTO.getNewUserList().forEach(newUser -> {
            if(!exUsers.contains(newUser)) {
                added.add(newUser);
            }
        });

        return added;
    }

    @Override
    public List<Long> getExcludedUsers(UserGroupUpdateDTO userGroupUpdateDTO) {

        List<Long> exUsers = userGroupRepository.findById(userGroupUpdateDTO.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("UserGroup Not Found")).getUserList()
                .stream().map(User::getId).collect(Collectors.toList());

        List<Long> excluded = new ArrayList<>();

        exUsers.forEach(exUser -> {
            if(!userGroupUpdateDTO.getNewUserList().contains(exUser)) {
                excluded.add(exUser);
            }
        });

        return excluded;

    }

    @Override
    @Transactional
    public void updateGroupInfo(UserGroupUpdateDTO userGroupUpdateDTO) {
        if(userGroupUpdateDTO.getDescription() != userGroupRepository.findById(userGroupUpdateDTO.getId()).orElseThrow().getDescription()) {
            userGroupRepository.updateDescription(userGroupUpdateDTO.getDescription(), userGroupUpdateDTO.getId());
        }
    }

    @Override
    public boolean checkUserGroup(Long id) {
        return userGroupRepository.findById(id).isPresent() ? true : false;
    }

}
