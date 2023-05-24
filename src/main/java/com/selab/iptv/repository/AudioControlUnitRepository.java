package com.selab.iptv.repository;

import com.selab.iptv.model.entity.AudioControlUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AudioControlUnitRepository extends JpaRepository<AudioControlUnit, Long> {
    Page<AudioControlUnit> findAllBy(Pageable pageable);
    Optional<AudioControlUnit> findByName(String name);

    Page<AudioControlUnit> findByNameContaining(String searchKeyword, Pageable pageable);
}
