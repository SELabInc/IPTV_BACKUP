package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TemplateList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemplateListRepository extends JpaRepository<TemplateList,Long> {
}
