package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForLiveSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TerminalGroupForLiveScheduleRepository extends JpaRepository<TerminalGroupForLiveSchedule, Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForLiveSchedule tgs  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
    List<TerminalGroupForLiveSchedule> findByTerminalGroupIdIn(List<Long> terminalGroupId);
    List<TerminalGroupForLiveSchedule> findByGroupId(Long id);
}
