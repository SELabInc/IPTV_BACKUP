package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.service.ContentService;
import com.selab.iptv.service.impl.fileUploader;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Slf4j
@Controller
@RequestMapping("/contents")
@RequiredArgsConstructor
public class ContentsController {

    private final ContentService contentService;
    private final fileUploader fileUploader;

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
    public ResponseEntity<PostResponseStatus> contentData(@RequestParam(value ="video",required = false) MultipartFile video, @RequestParam(value = "image",required = false) MultipartFile image,
                                                          @RequestParam(value = "mp3",required = false) MultipartFile mp3, ContentDTO contentDto) throws IOException {
        PostResponseStatus resultValue = PostResponseStatus.OK;

        long returnId = contentService.addContentData(contentDto);

        if(!image.isEmpty()){
            fileUploader.saveImage(image,returnId);
        }

        if(!video.isEmpty()){
            fileUploader.saveVideo(video,returnId);
        }

        if(!mp3.isEmpty()){
            fileUploader.saveMp3(mp3,returnId);
        }


        return new ResponseEntity<>(resultValue, HttpStatus.OK);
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

    @PostMapping("/management")
    public ResponseEntity<PostResponseStatus> addContentData(ContentDTO dto) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            contentService.addContentData(dto);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus nameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (contentService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @ResponseBody
    @PostMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> putContentData(@RequestParam(value = "image", required = false) MultipartFile image, ContentDTO contentDto) throws IOException {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            contentService.updateContent(image,contentDto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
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

}
