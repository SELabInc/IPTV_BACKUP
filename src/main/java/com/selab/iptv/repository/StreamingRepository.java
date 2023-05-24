package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Streaming;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StreamingRepository extends JpaRepository<Streaming, Long> {

    Optional<Streaming> findByName(String name);
    Page<Streaming> findByNameContaining(String searchKeyword, Pageable pageable);
}
