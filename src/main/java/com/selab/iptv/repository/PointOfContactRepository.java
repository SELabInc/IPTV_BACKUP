package com.selab.iptv.repository;

import com.selab.iptv.model.entity.PointOfContact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PointOfContactRepository extends JpaRepository<PointOfContact, Long> {
    Optional<PointOfContact> findByPointOfContactName(String name);
    List<PointOfContact> findByIdIn(List<Long> scheduleGroupList);
    Page<PointOfContact> findByPointOfContactNameContaining(String searchKeyword, Pageable pageable);
    Optional<PointOfContact> findFirstByOrderByIdDesc();
    PointOfContact findAllByPointOfContactName(String name);
    Optional<PointOfContact> findBySerialPort(String serialPort);
    @EntityGraph(attributePaths = "terminalGroupForPointOfContact")
    Page<PointOfContact> findAllBy(Pageable pageable);

}
