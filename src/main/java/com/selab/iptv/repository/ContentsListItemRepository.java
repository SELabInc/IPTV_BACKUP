package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentsListItemRepository extends JpaRepository<Template, Long> {

}
