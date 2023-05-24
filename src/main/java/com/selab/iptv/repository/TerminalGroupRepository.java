package com.selab.iptv.repository;

import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.entity.TerminalGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TerminalGroupRepository extends JpaRepository<TerminalGroup, Long> {
    Page<TerminalGroup> findAllBy(Pageable pageable);
    Optional<TerminalGroup> findByName(String name);
    @Modifying
    @Query("UPDATE TerminalGroup terminalGroup SET terminalGroup.description = :description , terminalGroup.registerDate = :now  where terminalGroup.id = :id")
    @Transactional
    void updateDescription(String description, Long id, LocalDateTime now);

    List<TerminalGroup> findByIdIn(List<Long> id);
    Page<TerminalGroupDTO> findByNameContaining(String searchKeyword, Pageable pageable);
}
