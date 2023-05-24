package com.selab.iptv.repository;

import com.selab.iptv.model.entity.LiveSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LiveScheduleRepository extends JpaRepository<LiveSchedule,Long> {
    Optional<LiveSchedule> findByName(String name);
    LiveSchedule findAllByName(String name);
    void deleteById(Long liveId);
    List<LiveSchedule> findAllById(Long id);
    List<LiveSchedule> findByIdIn(List<Long> terminalGroupId);
    Page<LiveSchedule> findByNameContaining(String searchKeyword, Pageable pageable);
}
