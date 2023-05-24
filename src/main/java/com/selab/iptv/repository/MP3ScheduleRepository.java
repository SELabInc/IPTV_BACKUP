package com.selab.iptv.repository;

import com.selab.iptv.model.entity.MP3Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MP3ScheduleRepository extends JpaRepository<MP3Schedule,Long> {
    Optional<MP3Schedule> findByName(String name);
    MP3Schedule findAllByName(String name);
    void deleteById(Long mp3Id);
    List<MP3Schedule> findAllById(Long id);
    Page<MP3Schedule> findByNameContaining(String searchKeyword, Pageable pageable);
    List<MP3Schedule> findByIdIn(List<Long> mp3ScheduleId);
}
