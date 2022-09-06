package com.selab.iptv.service;

import com.selab.iptv.model.bean.TvDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface TvService {

    boolean isExist(String name);
    Page<TvDTO> getAllTvList(Pageable pageable);
    void registerTvData(TvDTO tvDTO);
    TvDTO getTv(long id);
    void updateTvData(TvDTO tvDTO);
    void delete(Long id);
}
