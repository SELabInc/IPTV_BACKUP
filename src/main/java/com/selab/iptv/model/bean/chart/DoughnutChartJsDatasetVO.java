package com.selab.iptv.model.bean.chart;

import lombok.Value;

import java.util.List;

@Value
public class DoughnutChartJsDatasetVO<Y>{
    String label;
    List<Y> data;
}