package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.ContentWrapper;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.service.ContentService;

import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;

@Slf4j
@Controller
@RequestMapping("/contents")
@RequiredArgsConstructor
public class ContentsController {

    private final ContentService contentService;

    @GetMapping("/list")
    public ModelAndView contentsData(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size,
                                     String searchKeyword) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("contents/list");

        Page<ContentDTO> contentPage = contentService.getAllContent(pageable);
        Paginate paginate = new Paginate(contentPage.getNumber(), contentPage.getTotalPages());

        if(searchKeyword == null){
            contentPage = contentService.getAllContent(pageable);
        }else {
            contentPage = contentService.getContentSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("pageData", contentPage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> contentData(@RequestParam(value = "file", required = false) MultipartFile file,
                                                          ContentDTO contentDto) {
        try {
            if (file != null) {
                InputStream inputStream = file.getInputStream();
                String fileName = file.getOriginalFilename();
                String fileType = getFileTypeFromFileName(fileName);
                contentService.uploadFile(inputStream, fileName, contentDto);
            }
            return new ResponseEntity<>(PostResponseStatus.OK, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(PostResponseStatus.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private String getFileTypeFromFileName(String fileName) {
        if (fileName != null) {
            int dotIndex = fileName.lastIndexOf(".");
            if (dotIndex >= 0 && dotIndex < fileName.length() - 1) {
                return fileName.substring(dotIndex + 1);
            }
        }
        return null;
    }

    @GetMapping("/management/{id}")
    public ModelAndView contentManagement(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("contents/management");
        ContentDTO contentData = contentService.getContentData(id);
        modelAndView.addObject("pageData", contentData);
        return modelAndView;
    }

    @GetMapping("/add")
    public void contentAdd() {

    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus nameCheck(String title) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (contentService.isExist(title)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> deleteTcu(@PathVariable long id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            contentService.deleteContent(id);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @ResponseBody
    @GetMapping("/images/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable long id) {
        try {
            ContentWrapper<byte[]> contentWrapper = contentService.getImageData(id);
            byte[] imageBytes = contentWrapper.getContent();
            String contentType = contentWrapper.getContentType();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(contentType));
            headers.setContentLength(imageBytes.length);
            headers.setCacheControl(CacheControl.maxAge(Duration.ofHours(24))); // 24시간 캐시

            return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @ResponseBody
    @GetMapping("/videos/thumbnail/{id}")
    public ResponseEntity<byte[]> getVideosThumbnail(@PathVariable long id) {
        try {
            ContentWrapper<byte[]> contentWrapper = contentService.getVideoThumbnail(id);
            byte[] imageBytes = contentWrapper.getContent();
            String contentType = contentWrapper.getContentType();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(contentType));
            headers.setContentLength(imageBytes.length);
            headers.setCacheControl(CacheControl.maxAge(Duration.ofHours(24))); // 24시간 캐시

            return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
