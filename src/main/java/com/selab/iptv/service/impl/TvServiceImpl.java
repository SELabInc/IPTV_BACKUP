package com.selab.iptv.service.impl;

import com.selab.iptv.model.entity.Tv;
import com.selab.iptv.repository.TvRepository;
import com.selab.iptv.service.TvService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TvServiceImpl implements TvService {

    private final TvRepository tvRepository;

    @Override
    public List<Tv> getTvList() {
        return tvRepository.findAll();
    }

    @Override
    public List<Tv> getTvModelList(String brand) {
        return tvRepository.findByBrand(brand);
    }
}
