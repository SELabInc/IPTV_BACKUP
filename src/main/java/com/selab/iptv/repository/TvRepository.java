package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Tv;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TvRepository extends JpaRepository<Tv, Long> {
}
