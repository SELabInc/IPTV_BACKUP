package com.selab.iptv.service;

import com.selab.iptv.model.bean.StreamingDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StreamingService {
    Page<StreamingDTO> getAllStreamingPageList(Pageable pageable);

    StreamingDTO getStreaming(long id);

    void update(StreamingDTO streamingDTO);

    void delete(long id);

    void resister(StreamingDTO stringDTO);

    boolean isExist(String name);
    List<StreamingDTO> getAllTtsDTO();
    Page<StreamingDTO> getStreamingSearchList(String searchKeyword, Pageable pageable);
}
