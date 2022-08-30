package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TerminalGroupRepository extends JpaRepository<TerminalGroup, Long> {
    Page<TerminalGroup> findAllBy(Pageable pageable);
}
