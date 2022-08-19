package com.selab.iptv.repository;

import com.selab.iptv.model.entity.UserGroupAuth;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserGroupAuthRepository extends JpaRepository<UserGroupAuth, Long>{
	
}
