package com.selab.iptv.service;

import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.bean.TemplateProcessData;

public interface TemplateService {
    TemplateProcessData addTemplateDataType1(TemplateDataDTO templateDataDTO);
    boolean isExist(String name);
    void addTemplateData(TemplateDataDTO templateDataDTO);
}
