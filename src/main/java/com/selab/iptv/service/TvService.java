package com.selab.iptv.service;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TvDTO;
import com.selab.iptv.model.entity.Tv;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface TvService {
    List<Tv> getTvList();
    List<Tv> getTvModelList(String brand);
    boolean isExist(String name);
    Page<TvDTO> getAllTvList(Pageable pageable);
    void registerTvData(TvDTO tvDTO);
    TvDTO getTv(long id);
    void updateTvData(TvDTO tvDTO);
    void delete(Long id);
    List<TelevisionControlUnitDTO> getAllTcuList(Long id);
    void updateDeletedTcuTvId(List<Long> id);
    Page<TvDTO> getTvSearchList(String searchKeyword, Pageable pageable);
}
