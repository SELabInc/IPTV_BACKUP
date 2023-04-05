package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.entity.Content;
import com.selab.iptv.repository.ContentsRepository;
import com.selab.iptv.service.ContentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Service
@Slf4j
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final ContentsRepository contentsRepository;
    private final fileUploader fileUploader;
    @Value("${config.share-drive.auth.id}")
    private String shareDriveLoginId;

    @Value("${config.share-drive.auth.password}")
    private String shareDriveLoginPassword;


    @Value("${config.share-drive.address}")
    private String shareDriveAddress;

    @Value("${config.share-drive.domain}")
    private String shareDriveDomain;

    @Override
    public boolean isExist(String name) {
        return  contentsRepository.findByName(name).isPresent();
    }

    @Override
    public Page<ContentDTO> getAllContentNotInMp3(Pageable pageable) {
        List<Content> byContentTypeNotIn = contentsRepository.findByContentTypeNotIn(Arrays.asList(5));
        Page<Content> notInMp3TypePage = new PageImpl<>(byContentTypeNotIn,pageable,byContentTypeNotIn.size());
        return notInMp3TypePage.map(contentData -> new ContentDTO(contentData));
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
                .name(dto.getName()).description(dto.getDescription()).contentType(dto.getContentType()).url(dto.getUrl()).text(dto.getText())
                .filePath(dto.getFilePath()).thumbFilePath(dto.getThumbFilePath()).sec(dto.getSec()).registerDate(now()).fileExtension("자막").build();
        return contentsRepository.save(content).getId();
    }

    @Override
    public void deleteContent(Long id){
        Optional<Content> contentOptional = contentsRepository.findById(id);
        if(contentOptional.isPresent()){
            if( contentOptional.get().getFilePath() != null || contentOptional.get().getThumbFilePath() != null){
                fileUploader.deleteFileToShareDrive(contentOptional.get().getThumbFilePath());
                fileUploader.deleteFileToShareDrive(contentOptional.get().getFilePath());
            }
            contentsRepository.deleteById(id);
        }
    }

    @Override
    public void updateContent(MultipartFile image, ContentDTO dto) throws IOException {
        Optional<Content> contentOptional = contentsRepository.findById(dto.getId());
        if (contentOptional.isPresent()) {
            Content content = contentOptional.get();
            content.setSec(dto.getSec());
            content.setDescription(dto.getDescription());
            content.setText(dto.getText());
            content.setRegisterDate(now());
            contentsRepository.save(content);
            if(image != null){
                fileUploader.deleteFileToShareDrive(contentOptional.get().getThumbFilePath());
                fileUploader.saveImage(image,contentOptional.get().getId());
            }
            log.info("image is empty");
        }
    }

    @Override
    public List<ContentDTO> getMp3TypeContentDto() {
        return contentsRepository.findByContentType(5).stream().map(content -> new ContentDTO(content)).collect(Collectors.toList());
    }

    public ContentDTO entityToDTO(Content content){
        return new ContentDTO(content);
    }

    public String setType(String type) {

        String subtitle = "";
        if (type.equals("1")) {
            subtitle = "전체화면";
        } else if (type.equals("2")) {
            subtitle = "세로2분할";
        } else if (type.equals("3")) {
            subtitle = "가로2분할";
        } else {
            subtitle = "3분할";
        }
        return subtitle;
    }


    public String setPart(String value) {

        String part = "";
        if (value.equals("option1value")) {
            part = "영역1 컨텐츠 ";
        } else if (value.equals("option2value")) {
            part = "영역2 컨텐츠 ";
        } else if (value.equals("option3value")) {
            part = "영역3 컨텐츠 ";
        }

        return part;
    }


    @Override
    public Page<ContentDTO> getContentSearchList(String searchKeyword, Pageable pageable) {
        return contentsRepository.findByNameContaining(searchKeyword, pageable);
    }
}
