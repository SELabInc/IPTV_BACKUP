package com.selab.iptv.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/terminal")
public class TerminalController {


    @GetMapping("/list")
    public void getTerminalList() {

    }

    @GetMapping("/groupList")
    public void getTerminalGroupList() {

    }

    @GetMapping("/televisionList")
    public void getTelevisionList() {

    }

}
