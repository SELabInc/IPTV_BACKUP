package com.selab.iptv.controller;

import com.selab.iptv.model.entity.User;
import com.selab.iptv.service.UserService;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.Optional;

@Controller
@SuppressWarnings("EmptyMethod")
@Slf4j
public class LoginController {

    @Setter(onMethod_ = @Autowired)
    private UserService userService;

    @GetMapping("/login")
    public ModelAndView getSignIn(boolean fail) {
        ModelAndView modelAndView = new ModelAndView("login");
        if (fail) {
            modelAndView.addObject("message", "incorrect username or password.");
        }

        return modelAndView;
    }

    @GetMapping("/logout")
    public void getSignOut() {

    }

    @PostMapping("/loginFail")
    public String postLoginFail() {
        return "redirect:/login?fail=true";
    }

    @GetMapping("/accessDenied")
    public void getAccessDenied() {

    }

    @GetMapping("/approval")
    public ModelAndView userApproval(Principal principal, HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView();

        Optional<User> userApproval =  userService.getUser(principal.getName());

        if(userApproval.get().getApproval() == Long.valueOf(0)){
            modelAndView.setViewName("approval");
            return modelAndView;
        }
        modelAndView.setViewName("index");

        return modelAndView;
    }

}
