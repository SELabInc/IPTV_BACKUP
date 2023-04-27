package com.selab.iptv.repository;


import com.selab.iptv.model.entity.TTSSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TTSScheduleRepository extends JpaRepository<TTSSchedule,Long> {
    Optional<TTSSchedule> findByName(String name);
    TTSSchedule findAllByName(String name);
    void deleteById(Long id);
    List<TTSSchedule> findByIdIn(List<Long> ttsSchedulesId);
    List<TTSSchedule> findAllById(Long id);
    Page<TTSSchedule> findByNameContaining(String searchKeyword, Pageable pageable);
}
