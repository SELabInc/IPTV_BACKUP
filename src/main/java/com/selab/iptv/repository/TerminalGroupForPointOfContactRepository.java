package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TerminalGroupForPointOfContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TerminalGroupForPointOfContactRepository extends JpaRepository<TerminalGroupForPointOfContact,Long>{
    List<TerminalGroupForPointOfContact> findByIdIn(List<Long> terminalGroupIds);
    List<TerminalGroupForPointOfContact> findAllById(Long id);
    List<TerminalGroupForPointOfContact> deleteByIdIn(List<Long>  terminalGroupId);
}
