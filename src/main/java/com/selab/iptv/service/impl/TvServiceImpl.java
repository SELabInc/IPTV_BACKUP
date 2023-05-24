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

@Slf4j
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
        return tvRepository.findAll(pageable)
                .map(tv -> entityToDTO(tv));
    }

    @Override
    public void registerTvData(TvDTO tvDTO) {
        Tv tv = DTOToEntity(tvDTO);
        tv.setRegisterDate(LocalDateTime.now());
        tvRepository.save(tv);
    }

    @Override
    public TvDTO getTv(long id) {
        Tv tv = tvRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        );

        return entityToDTO(tv);
    }

    @Override
    public void updateTvData(TvDTO tvDTO) {
        Tv tv = DTOToEntity(tvDTO);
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
        return tcuList.stream().map(tcu -> new TelevisionControlUnitDTO(tcu)).collect(Collectors.toList());
    }

    @Override
    public void updateDeletedTcuTvId(List<Long> ids) {
        ids.forEach(id -> televisionControlUnitRepository.updateTcuTvId(1L,id));
    }

    TvDTO entityToDTO(Tv tv) {
        return TvDTO.builder()
                .id(tv.getId())
                .name(tv.getName())
                .brand(tv.getBrand())
                .modelName(tv.getModelName())
                .powerOffData(tv.getPowerOffData())
                .powerOnData(tv.getPowerOnData())
                .powerReData(tv.getPowerReData())
                .channelData(tv.getChannelData())
                .channelReData(tv.getChannelReData())
                .inputData(tv.getInputData())
                .inputReData(tv.getInputReData())
                .volumeData(tv.getVolumeData())
                .volumeReData(tv.getVolumeReData())
                .registerDate(tv.getRegisterDate())
                .level(tv.getLevel())
                .build();
    }

    Tv DTOToEntity(TvDTO tvDTO) {
        return Tv.builder()
                .name(tvDTO.getName())
                .brand(tvDTO.getBrand())
                .modelName(tvDTO.getModelName())
                .powerOffData(tvDTO.getPowerOffData())
                .powerOnData(tvDTO.getPowerOnData())
                .powerReData(tvDTO.getPowerReData())
                .channelData(tvDTO.getChannelData())
                .channelReData(tvDTO.getChannelReData())
                .inputData(tvDTO.getInputData())
                .inputReData(tvDTO.getInputReData())
                .volumeData(tvDTO.getVolumeData())
                .volumeReData(tvDTO.getVolumeReData())
                .registerDate(tvDTO.getRegisterDate())
                .level(tvDTO.getLevel())
                .build();
    }

    @Override
    public Page<TvDTO> getTvSearchList(String searchKeyword, Pageable pageable) {
        Page<Tv> tvList = tvRepository.findByNameContaining(searchKeyword, pageable);
        return tvList.map(tv -> entityToDTO(tv));
    }

}
