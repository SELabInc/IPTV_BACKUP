package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.entity.Content;
import com.selab.iptv.repository.ContentsRepository;
import com.selab.iptv.service.ContentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static java.time.LocalDateTime.now;

@Service
@Slf4j
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final ContentsRepository contentsRepository;

    @Override
    public boolean isExist(String name) {
        return  contentsRepository.findByName(name).isPresent();
    }

    @Override
    public Page<ContentDTO> getAllContent(Pageable pageable) {
        Page<Content> contents = contentsRepository.findAllBy(pageable);
        return contents.map(contentData -> new ContentDTO(contentData));
    }

    @Override
    public ContentDTO getContentData(Long id) {
        Optional<Content> optionalContent = contentsRepository.findById(id);
        if(!optionalContent.isPresent()){
            return new ContentDTO();
        }
        Content content = optionalContent.get();
        return entityToDTO(content);
    }

    @Override
    public long addContentData(ContentDTO dto) {
        Content content = new Content().builder()
                .name(dto.getName()).description(dto.getDescription()).contentType(dto.getContentType()).url(dto.getUrl())
                .filePath(dto.getFilePath()).thumbFilePath(dto.getThumbFilePath()).sec(dto.getSec()).registerDate(now()).build();
        return contentsRepository.save(content).getId();
    }

    public ContentDTO entityToDTO(Content content){
        return new ContentDTO(content);
    }


}
