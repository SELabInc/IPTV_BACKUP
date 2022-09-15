package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentsRepository extends JpaRepository<Content, Long> {
}
