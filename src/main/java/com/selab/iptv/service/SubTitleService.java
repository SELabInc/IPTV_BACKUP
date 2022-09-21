package com.selab.iptv.service;

import com.selab.iptv.model.bean.SubTitleDTO;
import com.selab.iptv.model.entity.SubTitle;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

public interface SubTitleService {
    Page<SubTitle> getAllTitleList(Pageable pageable);

    void register(SubTitleDTO subTitleDTO);

    SubTitleDTO getSubTitle(long id);

    void update(SubTitleDTO subTitleDTO);

    void delete(long id);

    boolean isExist(String name);
}
