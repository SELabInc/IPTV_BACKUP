package com.selab.iptv.repository;

import com.selab.iptv.model.entity.RelayServer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RelayServerRepository extends JpaRepository<RelayServer,Long> {
    Optional<RelayServer> findByName(String name);
}
