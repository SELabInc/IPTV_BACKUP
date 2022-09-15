package com.selab.iptv.repository;

import com.selab.iptv.model.entity.ContentsList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentsListRepository extends JpaRepository<ContentsList, Long> {
}
