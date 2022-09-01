package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TelevisionControlUnitRepository extends JpaRepository<TelevisionControlUnit, Long> {
    Page<TelevisionControlUnit> findAllBy(Pageable pageable);
    Optional<TelevisionControlUnit> findByName(String name);
}
