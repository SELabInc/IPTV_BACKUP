package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostUserResponseStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@Controller
@RequestMapping("/terminal")
public class TerminalController {

    @GetMapping("/add")
    public void terminalDataFormAdd() {

    }

    @GetMapping("/check")
    @ResponseBody
    public PostUserResponseStatus idCheck(String name) {
        PostUserResponseStatus resultValue = PostUserResponseStatus.OK;
//        if(userService.isExist(id)){
//            resultValue = PostUserResponseStatus.ID_DUPLICATED;
//        }
        return resultValue;
    }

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
