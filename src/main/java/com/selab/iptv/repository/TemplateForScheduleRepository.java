package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TemplateForSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TemplateForScheduleRepository extends JpaRepository<TemplateForSchedule,Long> {

    @Query(value = "SELECT GroupId FROM TemplateForSchedule tfs  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
}
