package com.selab.iptv.repository;

import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.model.entity.projection.UserGroupVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;
import java.util.Optional;

public interface UserGroupRepository extends PagingAndSortingRepository<UserGroup, Long> {
	Optional<UserGroup> findByName(String name);
	List<UserGroupVO> findAllBy();
	Page<UserGroup> findAllBy(Pageable pageable);
	boolean existsByName(String name);

	@Modifying
	@Query("UPDATE UserGroup u SET u.description = :description where u.id = :id")
	void updateDescription(String description, Long id);
}
