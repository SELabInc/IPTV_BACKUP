package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TelevisionControlUnitGroupRepository extends JpaRepository<TelevisionControlUnitGroup, Long> {
    Page<TelevisionControlUnitGroup> findAllBy(Pageable pageable);
    Optional<TelevisionControlUnitGroup> findByName(String name);
}
