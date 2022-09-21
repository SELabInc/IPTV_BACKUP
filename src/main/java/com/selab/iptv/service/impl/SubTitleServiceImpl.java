package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.SubTitleDTO;
import com.selab.iptv.model.bean.TvDTO;
import com.selab.iptv.model.entity.SubTitle;
import com.selab.iptv.model.entity.Tv;
import com.selab.iptv.repository.SubTitleRepository;
import com.selab.iptv.service.SubTitleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

import static java.time.LocalDateTime.now;


@Slf4j
@Service
@RequiredArgsConstructor
public class SubTitleServiceImpl implements SubTitleService {

    private final SubTitleRepository subTitleRepository;


    @Override
    public Page<SubTitle> getAllTitleList(Pageable pageable) {

        return subTitleRepository.findAll(pageable);
    }

    @Override
    public void register(SubTitleDTO subTitleDTO) {
        SubTitle subtitle = DTOToEntity(subTitleDTO);
        subTitleRepository.save(subtitle);
    }

    @Override
    public SubTitleDTO getSubTitle(long id) {
        SubTitle subTitle = subTitleRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id)));
        return EntityToDTO(subTitle);
    }

    @Override
    public void update(SubTitleDTO subTitleDTO) {
        Optional<SubTitle> subTitleOptional = subTitleRepository.findById(subTitleDTO.getId());
        if(subTitleOptional.isPresent()){
            SubTitle subTitle = DTOToEntity(subTitleDTO);
            subTitleRepository.save(subTitle);
        }

    }

    @Override
    public void delete(long id) {
        subTitleRepository.deleteById(id);
    }

    @Override
    public boolean isExist(String name) {

        return subTitleRepository.findByName(name).isPresent();
    }

    SubTitle DTOToEntity(SubTitleDTO subTitleDTO) {
        return SubTitle.builder()
                .id(subTitleDTO.getId())
                .name(subTitleDTO.getName())
                .description(subTitleDTO.getDescription())
                .registerDate(LocalDateTime.now())
                .build();
    }

    // TODO song : 시간 포맷 및 업데이트 확인 후 수정
    SubTitleDTO EntityToDTO(SubTitle subTitle) {
        return SubTitleDTO.builder()
                .id(subTitle.getId())
                .name(subTitle.getName())
                .description(subTitle.getDescription())
                .registerDate(subTitle.getRegisterDate())
                .build();
    }
}
