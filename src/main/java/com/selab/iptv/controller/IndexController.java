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
import java.util.stream.Collectors;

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
                                 String searchKeyword,
                                 Long terminalId) {

        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("index");

        Long defaultTerminalId = Long.valueOf(0);
        if(terminalId == null){
            terminalId = defaultTerminalId;
        }

        if(principal != null){
            Optional<User> userApproval = userService.getUser(principal.getName());
            modelAndView.addObject("userApproval",userApproval);
        }
        List<Monitor> monitorList = monitorService.getMonitor();

        List<Terminal> filteredTerminals = terminalService.getAllTerminalList(pageable).stream()
                .filter(terminal -> monitorList.stream().anyMatch(monitor -> monitor.getTerminalId().equals(terminal.getId())))
                .collect(Collectors.toList());

        int pageSize = pageable.getPageSize();
        int currentPage = pageable.getPageNumber();
        int startItem = currentPage * pageSize;
        List<Terminal> pagedTerminals;

        if (filteredTerminals.size() < startItem) {
            pagedTerminals = Collections.emptyList();
        } else {
            int toIndex = Math.min(startItem + pageSize, filteredTerminals.size());
            pagedTerminals = filteredTerminals.subList(startItem, toIndex);
        }

        Page<Terminal> terminalPage = new PageImpl<>(pagedTerminals, pageable, filteredTerminals.size());
        Paginate paginate = new Paginate(terminalPage.getNumber(), terminalPage.getTotalPages());

        if (searchKeyword == null) {
            terminalPage = new PageImpl<>(pagedTerminals, pageable, filteredTerminals.size());
        } else {
            terminalPage = terminalService.getTerminalSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("terminalPage", terminalPage);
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
