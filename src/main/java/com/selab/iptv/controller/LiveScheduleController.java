package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.service.LiveScheduleService;
import com.selab.iptv.service.StreamingService;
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
@RequiredArgsConstructor
@Controller
@RequestMapping("/live")
public class LiveScheduleController {

    private final LiveScheduleService liveScheduleService;
    private final TerminalService terminalGroupService;
    private final StreamingService streamingService;

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus templateNameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (liveScheduleService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        ModelAndView modelAndView = new ModelAndView("liveSchedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<LiveScheduleDTO> schedulePage = liveScheduleService.getAllScheduleList(pageable);
        Paginate paginate = new Paginate(schedulePage.getNumber(), schedulePage.getTotalPages());

        modelAndView.addObject("LiveScheduleList", schedulePage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/addData")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("liveSchedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<StreamingDTO> streamingList = streamingService.getAllTtsDTO();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("streamingList", streamingList);
        return modelAndView;
    }

    @PostMapping("/addData")
    public ResponseEntity<PostResponseStatus> resisterSchedule(LiveScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        liveScheduleService.addSchedule(dto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
