package com.selab.iptv.controller;

import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.service.TemplateService;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
    private final TemplateService templateService;
    private final TerminalService terminalGroupService;


    @GetMapping("/list")
    public String getList(){
        return "schedule/list";
    }

    @GetMapping("/add")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        return modelAndView;
    }

    @PostMapping("/add")
    public ModelAndView resisterSchedule(ScheduleDTO dto){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        return modelAndView;
    }
}
