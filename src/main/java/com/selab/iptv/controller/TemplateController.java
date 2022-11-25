package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.Content;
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
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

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

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("template/list");
        Page<TemplateDataDTO> templateDTOList = templateService.getTemplateDTOList(pageable);
        Paginate paginate = new Paginate(templateDTOList.getNumber(), templateDTOList.getTotalPages());
        modelAndView.addObject("templatePage", templateDTOList);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus templateNameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (templateService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/area")
    public ModelAndView templateArea(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size, String type) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("template/area");
        Page<ContentDTO> contents = contentService.getAllContentNotInMp3(pageable);
        String subtitle = contentService.setType(type);
        Paginate paginate = new Paginate(contents.getNumber(), contents.getTotalPages());
        modelAndView.addObject("subTitle", subtitle);
        modelAndView.addObject("pageData", contents);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> templateData(TemplateDataDTO templateDataDTO) {
        PostResponseStatus result = PostResponseStatus.OK;
        templateService.addTemplateData(templateDataDTO);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

//    @PostMapping("/search")
//    public String searchType(@RequestParam(defaultValue = "0") int page,
//                             @RequestParam(defaultValue = "10") int size, String optionType, Model model) {
//        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
//        Page<Content> searchData = templateService.getSearchData(optionType, pageable);
//        Paginate paginate = new Paginate(searchData.getNumber(), searchData.getTotalPages());
//        model.addAttribute("pageData", searchData);
//        model.addAttribute("paginate", paginate);
//        return "template/contentList";
//    }

    @RequestMapping("/search")
    public ResponseEntity searchType(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "10") int size, String optionType, Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        Page<Content> searchData = templateService.getSearchData(optionType, pageable);
        Paginate paginate = new Paginate(searchData.getNumber(), searchData.getTotalPages());
        model.addAttribute("pageData", searchData);
        model.addAttribute("paginate", paginate);
        return new ResponseEntity<>(model, HttpStatus.OK);
    }

// todo 이후에 템플릿 수정 삭제 기능 추가될 가능성 있음

}
