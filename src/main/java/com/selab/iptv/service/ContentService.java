package com.selab.iptv.service;

import com.selab.iptv.model.bean.ContentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContentService {

    Page<ContentDTO> getAllContent(Pageable pageable);
    ContentDTO getContentData(Long id);

}
