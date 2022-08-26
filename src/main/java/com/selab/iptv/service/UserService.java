package com.selab.iptv.service;

import com.selab.iptv.exception.UserGroupNotFoundException;
import com.selab.iptv.exception.UserNameValidationException;
import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.UserForGroupDTO;
import com.selab.iptv.model.entity.User;
import com.selab.iptv.model.entity.projection.UserGroupVO;
import com.selab.iptv.model.entity.projection.UserPageableInfoVO;
import com.selab.iptv.model.entity.projection.UserVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;

public interface UserService extends UserDetailsService {
	void addUser(String name, String password, String groupName) throws UserNameValidationException, UserPasswordValidationException, UserGroupNotFoundException;//삭제
	void addUser(String name, String password) throws UserNameValidationException, UserPasswordValidationException;//삭제
	void addUser(String name, String id, String password, String contact, String description) throws UserNameValidationException, UserPasswordValidationException;
	Optional<UserVO> getUser(long id);
	boolean isExist(String username);
	Page<UserPageableInfoVO> getAllUserList(Pageable pageable);
	void update(long id, String groupName) throws UserPasswordValidationException;
	void changePassword(long id, String password) throws UserPasswordValidationException;
	void disableUser(long id);
	void enableUser(long id);
	void removeUser(long id);
	List<UserGroupVO> getUserGroupList();
	List<UserForGroupDTO> getAllUserList();
	Optional<User> getUser(String id);
}
