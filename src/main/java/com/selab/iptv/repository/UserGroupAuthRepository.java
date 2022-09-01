package com.selab.iptv.repository;

import com.selab.iptv.model.entity.UserGroupAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserGroupAuthRepository extends JpaRepository<UserGroupAuth, Long>{
	void deleteByUserGroupId(Long id);
}
