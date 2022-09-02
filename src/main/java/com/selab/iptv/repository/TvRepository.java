package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Tv;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TvRepository extends JpaRepository<Tv, Long> {
    List<Tv> findByBrand(String brand);
}
