package com.selab.iptv.service;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.entity.Monitor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MonitorService {
    MonitorDTO getMonitor(Long terminalId);
    List<Monitor> getMonitor();
    Page<MonitorDTO> getFindAll(Pageable pageable);
    Page<MonitorDTO> getSearchMonitorList(String searchKeyword, Pageable pageable);
}
