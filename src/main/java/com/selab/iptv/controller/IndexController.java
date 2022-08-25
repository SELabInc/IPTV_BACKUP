package com.selab.iptv.controller;

import com.selab.iptv.exception.UserNameValidationException;
import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.PostUserResponseStatus;
import com.selab.iptv.service.UserService;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@Controller
public class IndexController {

    @Setter(onMethod_ = @Autowired)
    private UserService userService;

    @RequestMapping("/")
    public String getRoot() {
        return "index";
    }

    @RequestMapping("/test")
    public String getRoot1() {
        return "index_";
    }


    @GetMapping("/register")
    public void getSignUp() {

    }
    @GetMapping("/forgot")
    public void getForgotIdPwNoticePage() {

    }

    @ResponseBody
    @PostMapping("/register")
    public ResponseEntity<PostUserResponseStatus> postUser(String name, String id, String password, String contact, String description) {
        PostUserResponseStatus resultValue = PostUserResponseStatus.OK;

        try {
            userService.addUser(name, id, password, contact, description);
        } catch (UserNameValidationException e) {
            resultValue = PostUserResponseStatus.NAME_NOT_VALID;
        } catch (UserPasswordValidationException e) {
            resultValue = PostUserResponseStatus.PASSWORD_NOT_VALID;
        }

        return resultValue.equals(PostUserResponseStatus.OK) ?
                new ResponseEntity<>(resultValue, HttpStatus.CREATED) : new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostUserResponseStatus idCheck(String id) {
        PostUserResponseStatus resultValue = PostUserResponseStatus.OK;
        if(userService.isExist(id)){
            resultValue = PostUserResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }
}
