package com.selab.iptv.repository;

import com.selab.iptv.model.entity.PointOfContact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PointOfContactRepository extends JpaRepository<PointOfContact, Long> {
    List<PointOfContact> findByPointOfContactName(String name);
    List<PointOfContact> findByIdIn(List<Long> scheduleGroupList);
    Page<PointOfContact> findByPointOfContactNameContaining(String searchKeyword, Pageable pageable);
    List<PointOfContact> findBySerialPort(String serialPort);
    @EntityGraph(attributePaths = "terminalGroupForPointOfContact")
    Page<PointOfContact> findAllBy(Pageable pageable);
    boolean existsBySerialPort(String serialPort);
    boolean existsByPointOfContactName(String name);
}
