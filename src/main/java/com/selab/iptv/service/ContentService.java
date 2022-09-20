package com.selab.iptv.service;

import com.selab.iptv.model.bean.ContentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContentService {
    boolean isExist(String name);
    Page<ContentDTO> getAllContent(Pageable pageable);
    ContentDTO getContentData(Long id);
    long addContentData(ContentDTO dto);
//    void registerTvData(ContentDTO contentDto);
}
