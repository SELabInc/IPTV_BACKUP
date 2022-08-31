package com.selab.iptv.controller;

import com.selab.iptv.model.bean.UserForGroupDTO;
import com.selab.iptv.model.bean.UserGroupAddDTO;
import com.selab.iptv.model.bean.UserGroupListDTO;
import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.service.UserGroupService;
import com.selab.iptv.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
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

    @Value("${defaultUserGroup}")
    private Long defaultUserGroup;

    @GetMapping("/list")
    public ModelAndView getList( @RequestParam(defaultValue = "0") Integer page,
                                 @RequestParam(defaultValue = "10") Integer pageSize,
                                 @RequestParam(defaultValue = "id") String sortBy) {
        ModelAndView modelAndView = new ModelAndView("userGroupManagement/list");
        Page<UserGroupListDTO> userGroupList = userGroupService.findALL(page, pageSize, sortBy);
        modelAndView.addObject("list",userGroupList);
        modelAndView.addObject("total", userGroupList.getTotalElements());
        return modelAndView;
    }

    @GetMapping("/add")
    public ModelAndView getAdd() {
        ModelAndView modelAndView = new ModelAndView("userGroupManagement/add");
        List<UserForGroupDTO> users = userService.getAllUserList(defaultUserGroup);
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
    public String addGroup(UserGroupAddDTO userGroupAddDTO) {

        UserGroup userGroup = new UserGroup();
        userGroup.setName(userGroupAddDTO.getName());
        userGroup.setDescription(userGroupAddDTO.getDescription());
        Long groupId = userGroupService.addGroup(userGroup);

        userService.setUserGroup(userGroupAddDTO.getUserList(), groupId);

        return "redirect:userGroup/list";
    }
}
