package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TerminalGroupForScheduleRepository extends JpaRepository<TerminalGroupForSchedule, Long> {
    @Query(value = "SELECT GroupId FROM TerminalGroupForSchedule tgs  ORDER BY GroupId  DESC LIMIT 1;", nativeQuery = true)
    Optional<Integer> getLastGroupId();
    List<TerminalGroupForSchedule> findByGroupId(Long id);
    List<TerminalGroupForSchedule> findByTerminalGroupIdIn(List<Long> ids);

}
