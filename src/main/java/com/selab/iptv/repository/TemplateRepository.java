package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Content;
import com.selab.iptv.model.entity.Template;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TemplateRepository extends JpaRepository<Template, Long> {
    Optional<Template> findByName(String name);
}
