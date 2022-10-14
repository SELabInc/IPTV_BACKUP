package com.selab.iptv.controller;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.service.ContentService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/template")
@RequiredArgsConstructor
public class TemplateController {

    private final ContentService contentService;

    @GetMapping("/selectArea")
    public void selectTemplate() {

    }

    @GetMapping("/area")
    public ModelAndView templateArea(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size, String type, String part) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("template/area");
        Page<ContentDTO> contents = contentService.getAllContent(pageable);
        String subtitle = contentService.setType(type);
        String partName = contentService.setPart(part);
        Paginate paginate = new Paginate(contents.getNumber(), contents.getTotalPages());
        modelAndView.addObject("subTitle", subtitle);
        modelAndView.addObject("partName", partName);
        modelAndView.addObject("pageData", contents);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }
}
