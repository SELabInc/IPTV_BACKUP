package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Monitor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    Monitor findByTerminalId(Long terminalId);
    Page<Monitor> findAllByTerminalId(Long terminalId,Pageable pageable);
    Page<Monitor> findAll(Specification<Monitor> monitorSpecification, Pageable pageable);
}
