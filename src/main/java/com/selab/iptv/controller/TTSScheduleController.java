package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TTSScheduleDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.bean.TtsDTO;
import com.selab.iptv.service.TTSScheduleService;
import com.selab.iptv.service.TerminalService;
import com.selab.iptv.service.TtsService;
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
@RequestMapping("/ttsSchedule")
public class TTSScheduleController {
    private final TTSScheduleService ttsScheduleService;
    private final TerminalService terminalGroupService;
    private final TtsService ttsService;

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus templateNameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (ttsScheduleService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        ModelAndView modelAndView = new ModelAndView("ttsSchedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<TTSScheduleDTO> ttsSchedulePage = ttsScheduleService.getAllTTSScheduleList(pageable);
        Paginate paginate = new Paginate(ttsSchedulePage.getNumber(), ttsSchedulePage.getTotalPages());

        modelAndView.addObject("ttsSchedulePage", ttsSchedulePage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/addData")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("ttsSchedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TtsDTO> ttsList = ttsService.getAllTtsDTO();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("ttsList", ttsList);
        return modelAndView;
    }

    @PostMapping("/addData")
    public ResponseEntity<PostResponseStatus> resisterSchedule(TTSScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        ttsScheduleService.addTTSSchedule(dto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
