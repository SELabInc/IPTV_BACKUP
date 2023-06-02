package com.selab.iptv.repository;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.entity.Content;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContentRepository extends JpaRepository<Content, Long> {

    Page<Content> findAllBy(Pageable pageable);
    Optional<Content> findByTitle(String title);
    List<Content> findByType(String optionType);
    Page<Content> findByType(String optionType, Pageable paging);
    List<Content> findByTypeNotIn(List<String> asList);
    Page<ContentDTO> findByTitleContaining(String searchKeyword, Pageable pageable);
    Content findFirstByOrderByIdDesc();
}
