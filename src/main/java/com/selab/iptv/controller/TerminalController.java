package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostUserResponseStatus;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.TerminalService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/terminal")
@RequiredArgsConstructor
public class TerminalController {

    private final TerminalService terminalService;

    @GetMapping("/add")
    public void terminalDataFormAdd() {

    }

    @GetMapping("/check")
    @ResponseBody
    public PostUserResponseStatus idCheck(String name) {
        PostUserResponseStatus resultValue = PostUserResponseStatus.OK;
        if(terminalService.isExist(name)){
            resultValue = PostUserResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/list")
    public ModelAndView getTerminalList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("terminal/list");

        Page<Terminal> terminalPage = terminalService.getAllTerminalList(pageable);
        Paginate paginate = new Paginate(terminalPage.getNumber(), terminalPage.getTotalPages());

        modelAndView.addObject("terminalPage", terminalPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }


    @GetMapping("/groupList")
    public ModelAndView getTerminalGroupList(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("terminal/groupList");

        Page<TerminalGroup> pageData = terminalService.getAllTerminalGroupList(pageable);

        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());
        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @GetMapping("/televisionList")
    public void getTelevisionList() {

    }

}
