package com.selab.iptv.repository;

import com.selab.iptv.model.entity.FileServer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileServerRepository extends JpaRepository<FileServer,Long> {
}
