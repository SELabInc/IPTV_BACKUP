package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TtsDTO;
import com.selab.iptv.model.entity.Tts;
import com.selab.iptv.repository.TtsRepository;
import com.selab.iptv.service.TtsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class TtsServiceImpl implements TtsService {

    private final TtsRepository ttsRepository;

    @Override
    public void add(TtsDTO ttsDTO) {
        ttsRepository.save(DTOToEntity(ttsDTO));
    }

    @Override
    public Page<TtsDTO> getAllTtsList(Pageable pageable) {
        return ttsRepository.findAll(pageable).map(this::entityToDTO);
    }

    @Override
    public TtsDTO getTts(Long id) {
        Tts tts = ttsRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id)));
        return entityToDTO(tts);
    }

    @Override
    public void delete(Long id) {
        ttsRepository.deleteById(id);
    }

    @Override
    public void update(TtsDTO ttsDTO) {
        Optional<Tts> optionalTts = ttsRepository.findById(ttsDTO.getId());
        if (optionalTts.isPresent()) {
            ttsRepository.save(DTOToEntity(ttsDTO));
        }
    }

    @Override
    public Boolean isExist(String name) {
        return ttsRepository.existsByName(name);
    }

    @Override
    public List<TtsDTO> getAllTtsDTO() {
        return ttsRepository.findAll().stream().map(tts -> entityToDTO(tts)).collect(Collectors.toList());
    }


    Tts DTOToEntity(TtsDTO ttsDTO) {
        return Tts.builder()
                .id(ttsDTO.getId())
                .name(ttsDTO.getName())
                .description(ttsDTO.getDescription())
                .speed(ttsDTO.getSpeed())
                .conversion("F")
                .voice(ttsDTO.getVoice())
                .contents(ttsDTO.getContents())
                .registerDate(LocalDateTime.now())
                .build();
    }

    TtsDTO entityToDTO(Tts tts) {
        return TtsDTO.builder()
                .contents(tts.getContents())
                .conversion(tts.getConversion())
                .speed(tts.getSpeed())
                .voice(tts.getVoice())
                .id(tts.getId())
                .name(tts.getName())
                .description(tts.getDescription())
                .registerDate(tts.getRegisterDate())
                .build();
    }

    @Override
    public Page<TtsDTO> getTtsSearchList(String searchKeyword, Pageable pageable) {
        Page<Tts> ttsList = ttsRepository.findByNameContaining(searchKeyword, pageable);
        return ttsList.map(tts -> entityToDTO(tts));
    }
}
