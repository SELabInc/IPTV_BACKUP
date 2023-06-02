package com.selab.iptv.repository;

import com.selab.iptv.model.entity.ContentGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ContentGroupRepository extends JpaRepository<ContentGroup, Long> {
    @Query(value = "SELECT TemplatePartId FROM ContentGroup cg  ORDER BY TemplatePartId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastTemplatePartId();

}
