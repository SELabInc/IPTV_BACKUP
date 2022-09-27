package com.selab.iptv.controller;


import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.UserUpdateDTO;
import com.selab.iptv.model.entity.projection.UserGroupVO;
import com.selab.iptv.model.entity.projection.UserPageableInfoVO;
import com.selab.iptv.model.entity.projection.UserVO;
import com.selab.iptv.service.UserService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@Controller
@RequestMapping("/userManagement")
@RequiredArgsConstructor
public class IptvUserManagementController {

    private final UserService userService;

    @GetMapping("/list")
    public ModelAndView getUserTable(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("userManagement/list");
        Page<UserPageableInfoVO> userPage = userService.getAllUserList(pageable);
        Paginate paginate = new Paginate(userPage.getNumber(), userPage.getTotalPages());

        modelAndView.addObject("userPage", userPage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("userManagement/management");

        UserVO userVO = userService.getUser(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        );

        List<UserGroupVO> userGroups = userService.getUserGroupList();

        modelAndView.addObject("user", userVO);
        modelAndView.addObject("userGroups", userGroups);

        return modelAndView;
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> putUser(@PathVariable long id, @Valid UserUpdateDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            userService.update(id, dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable long id) {
        userService.removeUser(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
