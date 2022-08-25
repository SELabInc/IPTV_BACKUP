package com.selab.iptv.service.impl;

import com.selab.iptv.repository.UserGroupRepository;
import com.selab.iptv.service.UserGroupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserGroupServiceImpl implements UserGroupService {

    private final UserGroupRepository userGroupRepository;

    @Override
    public boolean checkName(String name) {

        return userGroupRepository.findByName(name).isEmpty() ? true : false;
    }
}
