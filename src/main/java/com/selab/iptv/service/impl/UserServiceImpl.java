package com.selab.iptv.service.impl;

import com.selab.iptv.exception.UserNameValidationException;
import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.Auth;
import com.selab.iptv.model.bean.UserDetailsImpl;
import com.selab.iptv.model.bean.UserForGroupDTO;
import com.selab.iptv.model.bean.UserUpdateDTO;
import com.selab.iptv.model.entity.User;
import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.model.entity.UserGroupAuth;
import com.selab.iptv.model.entity.projection.UserGroupVO;
import com.selab.iptv.model.entity.projection.UserPageableInfoVO;
import com.selab.iptv.model.entity.projection.UserVO;
import com.selab.iptv.repository.UserGroupRepository;
import com.selab.iptv.repository.UserRepository;
import com.selab.iptv.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = {Exception.class})
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserGroupRepository userGroupRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String DEFAULT_USER_GROUP_NAME = "None";

    @Value("${defaultUserGroup}")
    private Long defaultUserGroup;

    @Override
    @Transactional(readOnly = true)
    public Optional<UserVO> getUser(long id) {
        return userRepository.findUserVoById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isExist(String username) {

        return userRepository.findByUsername(username)
                .isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserPageableInfoVO> getAllUserList(Pageable pageable) {
        return userRepository.findAllBy(pageable);
    }

    @Override
    public void update(long id, UserUpdateDTO dto) {
        //todo approval 로직 추가
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            Optional<UserGroup> userGroupOptional = userGroupRepository.findByName(dto.getGroupName());
            if (userGroupOptional.isPresent()) {
                user.setUserGroup(userGroupOptional.get());
                user.setContact(dto.getContact());
                user.setDescription(dto.getDescription());
                user.setName(dto.getName());
                user.setRegisterDate(now());
                if(userGroupOptional.get().getId() != 1){
                    user.setApproval(1);
                }else{
                    user.setApproval(0);
                }
            } else {
                log.error(String.format("user group field update fail: userGroup(name:%s) not found", dto.getGroupName()));
            }
            userRepository.save(user);
        } else {
            log.error(String.format("user update fail: user(id:%s) not found", id));
        }
    }

    @Override
    public void removeUser(long id) {
        userRepository.deleteById(id);
    }

    @Override   // for security.core.userdetails.UserDetailsService
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(String.format("User name not found (name: %s)", username)));

        Auth[] auths = userEntity.getUserGroup()
                .getUserGroupAuthList()
                .stream()
                .map(UserGroupAuth::getAuth)
                .toArray(Auth[]::new);

        return new UserDetailsImpl(userEntity, auths);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserGroupVO> getUserGroupList() {
        return userGroupRepository.findAllBy();
    }

    @Override
    public Optional<User> getUser(String id) {
        return userRepository.findByUsername(id).isEmpty() ? Optional.empty() : userRepository.findByUsername(id);
    }

    @Override
    public void addUser(String name, String id, String password, String contact, String description) throws UserNameValidationException, UserPasswordValidationException {
        String encryptionPassword = passwordEncoder.encode(password);
        User user = new User().builder()
                .name(name)
                .username(id)
                .password(encryptionPassword)
                .contact(contact)
                .approval(0)
                .description(description).build();
        userRepository.save(user);
    }


    @Override
    public List<UserForGroupDTO> getAllUserList(Long id) {
        List<User> userList = userRepository.findByUserGroupId(id);

        return userList.stream().map(user -> new UserForGroupDTO(user)).collect(Collectors.toList());
    }

    @Override
    public void setUserGroup(List<Long> userList, Long groupId) {

        UserGroup userGroup = new UserGroup();
        userGroup.setId(groupId);

        userList.stream().forEach(userId ->
            userRepository.updateUserGroup(userGroup, userId)
        );
    }

    @Override
    public void updateGroup(Long groupId, List<Long> addedUsers, List<Long> excludedUsers) {

        UserGroup newUserGroup = new UserGroup();
        newUserGroup.setId(groupId);

        UserGroup noUserGroup = new UserGroup();
        noUserGroup.setId(defaultUserGroup);

        addedUsers.stream().forEach(userId ->
                userRepository.updateUserGroup(newUserGroup, userId)
        );

        excludedUsers.stream().forEach(userId ->
                userRepository.updateUserGroup(noUserGroup, userId)
        );
    }

    @Override
    @Transactional
    public void updateDeletedGroup(List<Long> userIds) {

        UserGroup userGroup = new UserGroup();
        userGroup.setId(defaultUserGroup);

        userIds.forEach(id ->
                userRepository.updateUserGroup(userGroup, id));
    }
}
