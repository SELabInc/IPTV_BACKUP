package com.selab.iptv.repository;

import com.selab.iptv.model.entity.Mp3TerminalGroupList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Mp3TerminalGroupListRepository extends JpaRepository<Mp3TerminalGroupList,Long> {
}
