package com.selab.iptv.repository;

import com.selab.iptv.model.bean.TelevisionControlUnitGroupDTO;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface TelevisionControlUnitGroupRepository extends JpaRepository<TelevisionControlUnitGroup, Long> {
    Page<TelevisionControlUnitGroup> findAllBy(Pageable pageable);

    Optional<TelevisionControlUnitGroup> findByName(String name);

    @Modifying
    @Query("UPDATE TelevisionControlUnitGroup tcu SET tcu.description = :description, tcu.registerDate = :now where tcu.id = :id")
    @Transactional
    void updateDescription(String description, Long id, LocalDateTime now);

    Page<TelevisionControlUnitGroupDTO> findByNameContaining(String searchKeyword, Pageable pageable);
}
