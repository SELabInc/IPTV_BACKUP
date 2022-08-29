package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Terminal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TerminalRepository extends JpaRepository<Terminal, Long> {
    Optional<Terminal> findByName(String name);

    Page<Terminal> findAllBy(Pageable pageable);
}
