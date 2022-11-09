package com.selab.iptv.repository;

import com.selab.iptv.model.entity.BroadcastServer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BroadcastServerRepository extends JpaRepository<BroadcastServer,Long> {
}
