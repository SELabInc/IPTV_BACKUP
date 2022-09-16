package com.selab.iptv.controller;

import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TerminalGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/contents")
@RequiredArgsConstructor
public class ContentsController {
    @GetMapping("/list")
    public void contentsData() {

    }
    @GetMapping("/add")
    public void contentsAdd() {

    }

}
