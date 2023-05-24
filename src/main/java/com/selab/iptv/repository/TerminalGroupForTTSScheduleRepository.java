package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForTTSSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TerminalGroupForTTSScheduleRepository extends JpaRepository<TerminalGroupForTTSSchedule,Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForTTSSchedule tgs  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
    List<TerminalGroupForTTSSchedule> findByGroupId(Long groupId);
    List<TerminalGroupForTTSSchedule> findByTerminalGroupIdIn(List<Long> terminalGroupId);
}
