package com.selab.iptv.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    @GetMapping("/list")
    public String getList(){
        return "schedule/list";
    }

    @GetMapping("/add")
    public String resister(){
        return "schedule/add";
    }
}
