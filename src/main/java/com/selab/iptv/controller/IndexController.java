package com.selab.iptv.controller;

import com.selab.iptv.exception.UserNameValidationException;
import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.service.MonitorService;
import com.selab.iptv.service.TerminalService;
import com.selab.iptv.service.UserService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.security.Principal;
import java.util.*;

@Slf4j
@Controller
@RequiredArgsConstructor
public class IndexController {
    private final UserService userService;
    private final TerminalService terminalService;
    private final MonitorService monitorService;

    @RequestMapping("/")
    public ModelAndView getIndex(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size,
                                 Principal principal,
                                 String searchKeyword) {
        ModelAndView modelAndView = new ModelAndView();
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "index");
        modelAndView.setViewName("index");
        if(principal != null){
            Optional<User> userApproval = userService.getUser(principal.getName());
            modelAndView.addObject("userApproval",userApproval);
        }

        Page<MonitorDTO> monitorList;
        Paginate paginate;
        if (searchKeyword == null) {
            monitorList = monitorService.getFindAll(pageable);
            paginate = new Paginate(monitorList.getNumber(), monitorList.getTotalPages());
        } else {
            monitorList = monitorService.getSearchMonitorList(searchKeyword, pageable);
            paginate = new Paginate(monitorList.getNumber(), monitorList.getTotalPages());
        }

        modelAndView.addObject("monitorList", monitorList);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/monitorView/{terminalId}")
    @ResponseBody
    public Map<String, Object> getMonitorView(@PathVariable Long terminalId) {
        Map<String, Object> response = new HashMap<>();
        MonitorDTO monitor = monitorService.getMonitor(terminalId);
        TerminalDTO terminal = terminalService.getTerminal(terminalId);

        response.put("monitor", monitor);
        response.put("terminal", terminal);
        return response;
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
    public ResponseEntity<PostResponseStatus> postUser(String name, String id, String password, String contact, String description) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            userService.addUser(name, id, password, contact, description);
        } catch (UserNameValidationException e) {
            resultValue = PostResponseStatus.NAME_NOT_VALID;
        } catch (UserPasswordValidationException e) {
            resultValue = PostResponseStatus.PASSWORD_NOT_VALID;
        }

        return resultValue.equals(PostResponseStatus.OK) ?
                new ResponseEntity<>(resultValue, HttpStatus.CREATED) : new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (userService.isExist(id)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

}
