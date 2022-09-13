package com.selab.iptv.repository;

import com.selab.iptv.model.entity.User;
import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.model.entity.projection.UserPageableInfoVO;
import com.selab.iptv.model.entity.projection.UserVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	@EntityGraph("joinUserAuth")
	Optional<User> findByUsername(String name);

	@Query("SELECT u FROM User u LEFT JOIN FETCH u.userGroup WHERE u.id = :id")
	Optional<UserVO> findUserVoById(long id);

	@Modifying
	@Query("UPDATE User u SET u.enabled = :enabled WHERE u.id = :id")
	void updateEnabled(long id, boolean enabled);

	@Modifying
	@Query("UPDATE User u SET u.password = :password WHERE u.id = :id")
	void updatePassword(long id, String password);

	@EntityGraph("joinUserGroup")
	Page<UserPageableInfoVO> findAllBy(Pageable pageable);

	List<User> findByUserGroupId(Long userGroupId);

	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.userGroup = :userGroup where u.id = :id")
	void updateUserGroup(UserGroup userGroup, Long id);
}
