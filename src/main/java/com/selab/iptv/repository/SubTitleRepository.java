package com.selab.iptv.repository;

import com.selab.iptv.model.entity.SubTitle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface SubTitleRepository extends JpaRepository<SubTitle, Long> {
    Optional<SubTitle> findByName(String name);
}
