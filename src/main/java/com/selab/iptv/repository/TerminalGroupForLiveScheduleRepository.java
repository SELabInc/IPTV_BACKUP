package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForLiveSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TerminalGroupForLiveScheduleRepository extends JpaRepository<TerminalGroupForLiveSchedule,Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForLiveSchedule tgs  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
}
