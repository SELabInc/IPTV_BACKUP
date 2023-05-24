package com.selab.iptv.controller;

import com.selab.iptv.exception.UserNameValidationException;
import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.bean.chart.DoughnutChartJsDatasetVO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.service.MonitorService;
import com.selab.iptv.service.TerminalService;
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
import org.springframework.web.servlet.ModelAndView;
import java.security.Principal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Controller
@RequiredArgsConstructor
public class IndexController {

    private final UserService userService;
    private final TerminalService terminalService;
    private final MonitorService monitorService;
    private final String SHARE_DRIVE_ROOT_DIRECTORY_IMAGES = "iptv-contents/monitor";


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

        Page<Terminal> terminalPage = terminalService.getAllTerminalList(pageable);
        Paginate paginate = new Paginate(terminalPage.getNumber(), terminalPage.getTotalPages());

        if (searchKeyword == null) {
            terminalPage = terminalService.getAllTerminalList(pageable);
        } else {
            terminalPage = terminalService.getTerminalSearchList(searchKeyword, pageable);
        }



        modelAndView.addObject("terminalPage", terminalPage);
        modelAndView.addObject("paginate", paginate);
        modelAndView.addObject("cpuChart", monitorService.getCpuChart(terminalId));
        modelAndView.addObject("ramChart", monitorService.getRamChart(terminalId));
        modelAndView.addObject("storageChart", monitorService.getStorageChart(terminalId));

        return modelAndView;
    }

    @GetMapping("/monitorView/{terminalId}")
    @ResponseBody
    public Map<String, Object> getMonitorView(@PathVariable long terminalId) {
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

    @ResponseBody
    @GetMapping("/cpuChart/{terminalId}")
    public ResponseEntity<DoughnutChartJsDatasetVO<Integer>> getCpuChart(@PathVariable long terminalId) {
        DoughnutChartJsDatasetVO<Integer> result = monitorService.getCpuChart(terminalId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @ResponseBody
    @GetMapping("/ramChart/{terminalId}")
    public ResponseEntity<DoughnutChartJsDatasetVO<Integer>>getRamChart(@PathVariable long terminalId) {
        DoughnutChartJsDatasetVO<Integer> result = monitorService.getRamChart(terminalId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @ResponseBody
    @GetMapping("/storageChart/{terminalId}")
    public ResponseEntity<DoughnutChartJsDatasetVO<Integer>> getStorageChart(@PathVariable long terminalId) {
        DoughnutChartJsDatasetVO<Integer> result = monitorService.getStorageChart(terminalId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
