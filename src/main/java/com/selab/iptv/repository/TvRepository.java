package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Tv;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TvRepository extends JpaRepository<Tv, Long> {

    Optional<Tv> findByName(String name);
    List<Tv> findByBrand(String brand);
    Page<Tv> findByNameContaining(String searchKeyword, Pageable pageable);
}
