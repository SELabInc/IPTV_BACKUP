package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.service.TemplateService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {
    private final TerminalService terminalGroupService;
    private final TemplateService templateService;


    @GetMapping("/list")
    public String getList(){
        return "schedule/list";
    }

    @GetMapping("/add")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);
        return modelAndView;
    }

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> resisterSchedule(ScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;


        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
