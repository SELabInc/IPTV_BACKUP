package com.selab.iptv.service;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.entity.Content;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TemplateService {
    boolean isExist(String name);
    void addTemplateData(TemplateDataDTO templateDataDTO);
    Page<TemplateDataDTO> getTemplateDTOList(Pageable pageable);
    List<TemplateDataDTO> getTemplateDTOList();
    Page<Content> getSearchData(String optionType, Pageable pageable);
    Page<ContentDTO> getTypeSearchData(String optionType, Pageable pageable);
//    Map<Integer, Template> getTemplate(Long id);
//    List<Content> getContents(Long groupId);
}
