package com.selab.iptv.controller;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.service.ContentService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/contents")
@RequiredArgsConstructor
public class ContentsController {

    private final ContentService contentService;

    @GetMapping("/list")
    public ModelAndView contentsData(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("contents/list");

        Page<ContentDTO> contentPage = contentService.getAllContent(pageable);
        Paginate paginate = new Paginate(contentPage.getNumber(), contentPage.getTotalPages());

        modelAndView.addObject("pageData", contentPage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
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


}
