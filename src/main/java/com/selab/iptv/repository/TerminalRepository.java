package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TerminalRepository extends JpaRepository<TerminalEntity, Long> {
}
