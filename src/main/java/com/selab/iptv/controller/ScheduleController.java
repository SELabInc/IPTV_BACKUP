package com.selab.iptv.controller;

import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.TemplateService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {
    private final TemplateService templateService;
    private final TerminalService terminalService;

    @GetMapping("/list")
    public String getList(){
        return "schedule/list";
    }

    @GetMapping("/add")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalService.getAllTerminalGroupDto();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        return modelAndView;
    }
}
