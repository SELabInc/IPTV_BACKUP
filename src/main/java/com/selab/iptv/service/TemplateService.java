package com.selab.iptv.service;

import com.selab.iptv.model.bean.TemplateDataDTO;

public interface TemplateService {
    boolean isExist(String name);
    void addTemplateData(TemplateDataDTO templateDataDTO);
//    List<TemplateDataDTO>
}
