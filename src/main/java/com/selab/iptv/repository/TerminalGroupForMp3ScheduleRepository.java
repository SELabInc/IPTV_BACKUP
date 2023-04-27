package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForMp3Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TerminalGroupForMp3ScheduleRepository extends JpaRepository<TerminalGroupForMp3Schedule,Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForMp3Schedule tgm  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
    List<TerminalGroupForMp3Schedule> findByGroupId(Long id);
    List<TerminalGroupForMp3Schedule> findByTerminalGroupIdIn(List<Long> terminalGroupId);
}
