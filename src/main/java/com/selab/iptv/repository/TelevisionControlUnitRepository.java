package com.selab.iptv.repository;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface TelevisionControlUnitRepository extends JpaRepository<TelevisionControlUnit, Long> {
    @Query( value = "SELECT tcu FROM TelevisionControlUnit tcu" +
            " JOIN FETCH tcu.group" +
            " JOIN FETCH tcu.tv",
            countQuery = "SELECT COUNT(tcu.name) FROM TelevisionControlUnit tcu")
    Page<TelevisionControlUnit> findAllBy(Pageable pageable);
    Optional<TelevisionControlUnit> findByName(String name);
    @Query( value = "SELECT tcu FROM TelevisionControlUnit tcu" +
            " JOIN FETCH tcu.group" +
            " JOIN FETCH tcu.tv" +
            " WHERE tcu.id = :id")
    Optional<TelevisionControlUnit> findById(long id);

    List<TelevisionControlUnit> findByGroupId(Long id);
    @Modifying
    @Query("UPDATE TelevisionControlUnit tcu SET tcu.group.id = :id where tcu.id = :tcuId")
    @Transactional
    void updateTcuGroup(long id, Long tcuId);

    List<TelevisionControlUnit> findByTvId(Long id);
    @Modifying
    @Query("UPDATE TelevisionControlUnit t SET t.tv.id = :tvId where t.id = :tcuId")
    @Transactional
    void updateTcuTvId(Long tvId, Long tcuId);

    Page<TelevisionControlUnit> findByNameContaining(String searchKeyword, Pageable pageable);
}
