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
public interface ContentsRepository extends JpaRepository<Content, Long> {

    Page<Content> findAllBy(Pageable pageable);

    Optional<Content> findByName(String name);
    List<Content> findByContentType(Integer optionType);
    Page<Content> findByContentType(int parseInt, Pageable paging);
    List<Content> findByContentTypeNotIn(List<Integer> asList);
    Page<ContentDTO> findByNameContaining(String searchKeyword, Pageable pageable);
}
