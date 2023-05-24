package com.selab.iptv.controller;

import com.selab.iptv.model.entity.User;
import com.selab.iptv.service.UserService;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.security.Principal;
import java.util.Optional;

@Controller
@SuppressWarnings("EmptyMethod")
@Slf4j
public class LoginController {

    @Setter(onMethod_ = @Autowired)
    private UserService userService;

    @GetMapping("/login")
    public void getLogin(Model model, @RequestParam(name = "fail", defaultValue = "false") boolean fail) {
        String message = null;
        if (fail) {
            message = "로그인 정보가 올바르지 않습니다";
        }

        model.addAttribute("message", message);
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
    public String userApproval(Principal principal){
        Optional<User> userApproval =  userService.getUser(principal.getName());
        if(userApproval.get().getApproval() == 0){
            return "redirect:/approval";
        }
        return "forward:/";
    }

}
