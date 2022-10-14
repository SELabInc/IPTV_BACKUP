package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Tts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TtsRepository extends JpaRepository<Tts, Long> {
    boolean existsByName(String name);

}
