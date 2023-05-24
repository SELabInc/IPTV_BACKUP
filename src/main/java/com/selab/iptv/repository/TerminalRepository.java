package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Terminal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Repository
public interface TerminalRepository extends JpaRepository<Terminal, Long> {
    Optional<Terminal> findByName(String name);
    Page<Terminal> findByNameContaining(String searchKeyword, Pageable pageable);
    Page<Terminal> findAllBy(Pageable pageable);
    List<Terminal> findByTerminalGroupId(Long id);
    @Modifying
    @Query("UPDATE Terminal t SET t.terminalGroup.id = :groupId where t.id = :terminalId")
    @Transactional
    void updateTerminalGroup(Long groupId, Long terminalId);

    List<Terminal> findByAudioControlUnitId(Long id);
    @Modifying
    @Query("UPDATE Terminal t SET t.audioControlUnit.id = :acuId where t.id = :terminalId")
    @Transactional
    void updateTerminalAcuId(Long acuId, Long terminalId);
}
