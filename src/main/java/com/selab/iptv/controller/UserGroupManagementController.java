package com.selab.iptv.controller;

import com.selab.iptv.model.bean.UserForGroupDTO;
import com.selab.iptv.service.UserGroupService;
import com.selab.iptv.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/userGroup")
@RequiredArgsConstructor
public class UserGroupManagementController {

    private final UserService userService;
    private final UserGroupService userGroupService;

    @GetMapping("/add")
    public ModelAndView getAdd() {
        ModelAndView modelAndView = new ModelAndView("userGroupManagement/add");
        List<UserForGroupDTO> users = userService.getAllUserList();
        modelAndView.addObject("users", users);
        return modelAndView;
    }

    @GetMapping("/add/nameCheck")
    @ResponseBody
    public ResponseEntity<String> checkName(@RequestParam("groupname") String name) {

        if(userGroupService.checkName(name)){
            return new ResponseEntity<>(name, HttpStatus.OK);
        }else {
            return new ResponseEntity<>(name, HttpStatus.IM_USED);
        }
    }

    @PostMapping("/add")
    public ModelAndView addGroup() {

        return new ModelAndView();
    }
}
