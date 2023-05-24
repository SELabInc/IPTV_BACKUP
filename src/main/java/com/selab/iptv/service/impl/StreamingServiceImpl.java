package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.StreamingDTO;
import com.selab.iptv.model.entity.Streaming;
import com.selab.iptv.repository.StreamingRepository;
import com.selab.iptv.service.StreamingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class StreamingServiceImpl implements StreamingService {

    private final StreamingRepository streamingRepository;

    @Override
    public Page<StreamingDTO> getAllStreamingPageList(Pageable pageable) {
        return streamingRepository.findAll(pageable).map(list -> entityToDTO(list));
    }

    @Override
    public StreamingDTO getStreaming(long id) {
        Streaming streaming = streamingRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id)));
        return entityToDTO(streaming);
    }

    @Override
    public void update(StreamingDTO streamingDTO) {
        Optional<Streaming> streamingOptional = streamingRepository.findById(streamingDTO.getId());
        if(streamingOptional.isPresent()){
            Streaming streaming = DTOToEntity(streamingDTO);
            streamingRepository.save(streaming);
        }
    }

    @Override
    public void delete(long id) {
        streamingRepository.deleteById(id);
    }

    @Override
    public void resister(StreamingDTO stringDTO) {
        streamingRepository.save(DTOToEntity(stringDTO));
    }

    @Override
    public boolean isExist(String name) {
        return streamingRepository.findByName(name).isPresent();
    }

    @Override
    public List<StreamingDTO> getAllTtsDTO() {
        return streamingRepository.findAll().stream().map(streaming -> entityToDTO(streaming)).collect(Collectors.toList());
    }


    StreamingDTO entityToDTO(Streaming streaming){
        return StreamingDTO.builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .description(streaming.getDescription())
                .registerDate(streaming.getRegisterDate())
                .ip(streaming.getIp())
                .protocol(streaming.getProtocol())
                .port(streaming.getPort())
                .build();
    }
    Streaming DTOToEntity(StreamingDTO streamingDTO){
        return Streaming.builder()
                .id(streamingDTO.getId())
                .name(streamingDTO.getName())
                .description(streamingDTO.getDescription())
                .registerDate(LocalDateTime.now())
                .ip(streamingDTO.getIp())
                .protocol(streamingDTO.getProtocol())
                .port(streamingDTO.getPort())
                .build();
    }

    @Override
    public Page<StreamingDTO> getStreamingSearchList(String searchKeyword, Pageable pageable) {
        Page<Streaming> streamingList = streamingRepository.findByNameContaining(searchKeyword, pageable);
        return streamingList.map(streaming -> entityToDTO(streaming));
    }
}
