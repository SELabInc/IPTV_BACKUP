package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.bean.chart.DoughnutChartJsDatasetVO;
import com.selab.iptv.model.entity.Monitor;
import com.selab.iptv.repository.MonitorRepository;
import com.selab.iptv.service.MonitorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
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
    public DoughnutChartJsDatasetVO<Integer> getCpuChart(Long terminalId) {
        Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "updateDate"));
        List<Monitor> entityList = monitorRepository.findAllByTerminalId(terminalId, pageable).getContent();
        List<Integer> cpuList = new ArrayList<>();

        entityList.forEach(monitor -> {
            cpuList.add(monitor.getCpu());
            cpuList.add(monitor.getTCpu());
        });

        return new DoughnutChartJsDatasetVO<>("cpu", cpuList);
    }

    @Override
    public DoughnutChartJsDatasetVO<Integer> getRamChart(Long terminalId) {
        Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "updateDate"));
        List<Monitor> entityList = monitorRepository.findAllByTerminalId(terminalId, pageable).getContent();
        List<Integer> ramList = new ArrayList<>();

        entityList.forEach(monitor -> {
            ramList.add(monitor.getURam());
            ramList.add(monitor.getTRam());
        });

        return new DoughnutChartJsDatasetVO<>("ram", ramList);
    }

    @Override
    public DoughnutChartJsDatasetVO<Integer> getStorageChart(Long terminalId) {
        Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "updateDate"));
        List<Monitor> entityList = monitorRepository.findAllByTerminalId(terminalId, pageable).getContent();
        List<Integer> storageList = new ArrayList<>();

        entityList.forEach(monitor -> {
            storageList.add(monitor.getUStorage());
            storageList.add(monitor.getTStorage());
        });

        return new DoughnutChartJsDatasetVO<>("cpu", storageList);
    }
}
