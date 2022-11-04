package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.service.ContentService;
import com.selab.iptv.service.TemplateService;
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
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/template")
@RequiredArgsConstructor
public class TemplateController {

    private final ContentService contentService;
    private final TemplateService templateService;

    @GetMapping("/selectArea")
    public void selectTemplate() {

    }

    @GetMapping("/area")
    public ModelAndView templateArea(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size, String type) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("template/area");
        Page<ContentDTO> contents = contentService.getAllContent(pageable);
        String subtitle = contentService.setType(type);
//        String partName = contentService.setPart(part);
        Paginate paginate = new Paginate(contents.getNumber(), contents.getTotalPages());
        modelAndView.addObject("subTitle", subtitle);
//        modelAndView.addObject("partName", partName);
        modelAndView.addObject("pageData", contents);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @PostMapping("/addType1")
    public ResponseEntity<TemplateProcessData> templateData(TemplateDataDTO templateDataDTO) {
        TemplateProcessData data = templateService.addTemplateDataType1(templateDataDTO);
        return new ResponseEntity<>(data, HttpStatus.OK);
    }

    @GetMapping("/addTemplateType1/{templateId}/{contentId}")
    public ResponseEntity<PostResponseStatus> templateDataType1(@PathVariable String contentId, @PathVariable String templateId) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        log.info(contentId);
        log.info(templateId);

        //어떤 타입의 어느 영역인지랑, 컨텐츠 리스트
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/templateRegister")
    public ModelAndView templateRegister() {

        ModelAndView modelAndView = new ModelAndView("template/templateRegister");

        return modelAndView;
    }

    @GetMapping("/areaTest")
    public ModelAndView templateAreaTest() {

        ModelAndView modelAndView = new ModelAndView("template/areaTest");

        return modelAndView;
    }

}
