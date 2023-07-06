package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.entity.Monitor;
import com.selab.iptv.repository.MonitorRepository;
import com.selab.iptv.service.MonitorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class MonitorServiceImpl implements MonitorService {

    private final MonitorRepository monitorRepository;

    @Override
    public MonitorDTO entityToDto(Monitor monitor) {
        return MonitorDTO.builder().index(monitor.getIndex()).terminalId(monitor.getTerminalId()).scheduleName(monitor.getScheduleName()).cpu(monitor.getCpu())
                .tRam(monitor.getTRam()).uRam(monitor.getURam()).tStorage(monitor.getTStorage()).uStorage(monitor.getUStorage()).status(monitor.getStatus()).updateDate(monitor.getUpdateDate()).build();
    }

    @Override
    public MonitorDTO getMonitor(Long terminalId) {
        Monitor monitor = monitorRepository.findByTerminalId(terminalId);
        return entityToDto(monitor);
    }

    @Override
    public List<Monitor> getMonitor() {
        return monitorRepository.findAll();
    }
}
