package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.service.ContentService;
import com.selab.iptv.service.Mp3SchedulerService;
import com.selab.iptv.service.TerminalService;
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

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/mp3schedule")
@RequiredArgsConstructor
public class Mp3SchedulerController {
    private final Mp3SchedulerService mp3SchedulerService;
    private final TerminalService terminalGroupService;
    private final ContentService contentService;
    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        ModelAndView modelAndView = new ModelAndView("mp3Schedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<Mp3ScheduleDTO> schedulePage = mp3SchedulerService.getAllScheduleList(pageable);
        Paginate paginate = new Paginate(schedulePage.getNumber(), schedulePage.getTotalPages());

        modelAndView.addObject("scheduleList", schedulePage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }
    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus templateNameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (mp3SchedulerService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/addData")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("mp3Schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<ContentDTO> mp3ContentList = contentService.getMp3TypeContentDto();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("mp3ContentList", mp3ContentList);
        return modelAndView;
    }

    @PostMapping("/addData")
    public ResponseEntity<PostResponseStatus> resisterSchedule(Mp3ScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        mp3SchedulerService.addSchedule(dto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
