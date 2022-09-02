package com.selab.iptv.service;

import com.selab.iptv.model.entity.Tv;

import java.util.List;

public interface TvService {

    List<Tv> getTvList();

    List<Tv> getTvModelList(String brand);
}
