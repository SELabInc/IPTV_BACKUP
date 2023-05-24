package com.selab.iptv.service;

import com.selab.iptv.model.bean.MonitorDTO;
import com.selab.iptv.model.bean.chart.DoughnutChartJsDatasetVO;
import com.selab.iptv.model.entity.Monitor;

public interface MonitorService {
    MonitorDTO entityToDto(Monitor monitor);
    MonitorDTO getMonitor(Long terminalId);
    DoughnutChartJsDatasetVO<Integer> getCpuChart(Long terminalId);
    DoughnutChartJsDatasetVO<Integer> getRamChart(Long terminalId);
    DoughnutChartJsDatasetVO<Integer> getStorageChart(Long terminalId);
}
