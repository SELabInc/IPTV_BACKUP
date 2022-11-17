package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForMp3Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TerminalGroupForMp3ScheduleRepository extends JpaRepository<TerminalGroupForMp3Schedule,Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForMp3Schedule tgm  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
}
