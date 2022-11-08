package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TerminalGroupListRepository extends JpaRepository<TerminalGroupList, Long> {
}
