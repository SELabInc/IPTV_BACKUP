package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TvDTO;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.Tv;
import com.selab.iptv.repository.TelevisionControlUnitRepository;
import com.selab.iptv.repository.TvRepository;
import com.selab.iptv.service.TvService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import static com.selab.iptv.model.bean.TvDTO.entityToDTO;

@Service
@RequiredArgsConstructor
public class TvServiceImpl implements TvService {

    private final TvRepository tvRepository;
    private final TelevisionControlUnitRepository televisionControlUnitRepository;

    @Override
    public List<Tv> getTvList() {
        return tvRepository.findAll();
    }

    @Override
    public List<Tv> getTvModelList(String brand) {
        return tvRepository.findByBrand(brand);
    }

    @Override
    public boolean isExist(String name) {
        return tvRepository.findByName(name).isPresent();
    }

    @Override
    public Page<TvDTO> getAllTvList(Pageable pageable) {
        return tvRepository.findAll(pageable).map(TvDTO::entityToDTO);
    }

    @Override
    public void registerTvData(TvDTO tvDTO) {
        Tv tv = tvDTO.dtoToEntity();
        tv.setRegisterDate(LocalDateTime.now());
        tvRepository.save(tv);
    }

    @Override
    public TvDTO getTv(long id) {
        Tv tv = tvRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id)));

        return entityToDTO(tv);
    }

    @Override
    public void updateTvData(TvDTO tvDTO) {
        Tv tv = tvDTO.dtoToEntity();
        tv.setId(tvDTO.getId());
        tv.setRegisterDate(LocalDateTime.now());
        tvRepository.save(tv);
    }

    @Override
    public void delete(Long id) {

        tvRepository.deleteById(id);
    }

    @Override
    public List<TelevisionControlUnitDTO> getAllTcuList(Long id) {
        List<TelevisionControlUnit> tcuList = televisionControlUnitRepository.findByTvId(id);
        return tcuList.stream().map(TelevisionControlUnitDTO::new).collect(Collectors.toList());
    }

    @Override
    public void updateDeletedTcuTvId(List<Long> ids) {
        ids.forEach(id -> televisionControlUnitRepository.updateTcuTvId(1L,id));
    }


    @Override
    public Page<TvDTO> getTvSearchList(String searchKeyword, Pageable pageable) {
        Page<Tv> tvList = tvRepository.findByNameContaining(searchKeyword, pageable);
        return tvList.map(TvDTO::entityToDTO);
    }

}
