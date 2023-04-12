package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Optional<Schedule> findByName(String name);
    Schedule findAllByName(String name);
    void deleteById(Long scheduleId);
    List<Schedule> findAllById(Long scheduleId);
    Page<Schedule> findByNameContaining(String searchKeyword, Pageable pageable);
    List<Schedule> findByTerminalGroup(Long terminalGroup);
}
