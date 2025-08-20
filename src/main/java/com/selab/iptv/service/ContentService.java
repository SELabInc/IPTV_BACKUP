package com.selab.iptv.service;

import com.jcraft.jsch.JSchException;
import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.ContentWrapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface ContentService {
    String setType (String type);
    String setPart (String value);
    boolean isExist(String name);
    Page<ContentDTO> getAllContent(Pageable pageable);
    ContentDTO getContentData(Long id);
    void deleteContent(Long id) throws JSchException;
    void updateContent(@RequestParam(value = "image", required = false) MultipartFile image,ContentDTO dto) throws IOException;
    List<ContentDTO> getMp3TypeContentDto();
    Page<ContentDTO> getAllContentNotInMp3(Pageable pageable);
    Page<ContentDTO> getContentSearchList(String searchKeyword, Pageable pageable);
    File uploadFile(InputStream inputStream, String fileName, ContentDTO dto) throws IOException;
    ContentWrapper<byte[]> getImageData(long contentId);
    ContentWrapper<byte[]> getVideoThumbnail(long contentId);
}
