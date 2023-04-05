package com.selab.iptv.service;

import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.bean.TtsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TtsService {
    void add(TtsDTO ttsDTO);

    Page<TtsDTO> getAllTtsList(Pageable pageable);

    TtsDTO getTts(Long id);

    void delete(Long id);

    void update(TtsDTO ttsDTO);

    Boolean isExist(String name);
    List<TtsDTO> getAllTtsDTO();
    Page<TtsDTO> getTtsSearchList(String searchKeyword, Pageable pageable);
}
