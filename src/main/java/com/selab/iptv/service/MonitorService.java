package com.selab.iptv.service;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.entity.Monitor;

import java.util.List;

public interface MonitorService {
    MonitorDTO entityToDto(Monitor monitor);
    MonitorDTO getMonitor(Long terminalId);
    List<Monitor> getMonitor();
}
