package com.selab.iptv.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/televisionControlUnit")
public class TelevisionControlUnitController {

    @GetMapping("/list")
    public void getList() {

    }

    @GetMapping("/groupList")
    public void getGroupList() {

    }
}
