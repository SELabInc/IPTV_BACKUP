package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Monitor;
import com.selab.iptv.model.entity.projection.TerminalScheduleVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    @Query("SELECT m FROM Monitor m WHERE m.terminal.id = :terminalId")
    Monitor findByTerminalId(Long terminalId);
    Page<Monitor> findAllByTerminalId(Long terminalId, Pageable pageable);

    @Query(value = "SELECT m FROM Monitor m JOIN FETCH m.terminal t",
           countQuery = "SELECT count(m) FROM Monitor m")
    Page<TerminalScheduleVO> findAllWithTerminalName(Pageable pageable);

    @Query(value = "SELECT m FROM Monitor m JOIN FETCH m.terminal t",
            countQuery = "SELECT count(m) FROM Monitor m")
    Page<TerminalScheduleVO> findAll(Specification<Monitor> monitorSpecification, Pageable pageable);
}
