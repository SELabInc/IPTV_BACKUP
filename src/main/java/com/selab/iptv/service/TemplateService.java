package com.selab.iptv.service;

import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TemplateService {
    boolean isExist(String name);
    void addTemplateData(TemplateDataDTO templateDataDTO);
    Page<TemplateDataDTO> getTemplateDTOList(Pageable pageable);
    List<TemplateDataDTO> getTemplateDTOList();

}
