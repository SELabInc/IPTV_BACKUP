package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TTSTerminalGroupList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TTSTerminalGroupListRepository extends JpaRepository<TTSTerminalGroupList,Long> {
}
