package com.selab.iptv.service;

import com.selab.iptv.model.bean.TemplateDataDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TemplateService {
    boolean isExist(String name);
    void addTemplateData(TemplateDataDTO templateDataDTO);
    Page<TemplateDataDTO> getTemplateDTOList(Pageable pageable);
}
