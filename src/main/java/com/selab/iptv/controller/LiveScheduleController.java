package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.LiveSchedule;
import com.selab.iptv.service.LiveScheduleService;
import com.selab.iptv.service.StreamingService;
import com.selab.iptv.service.TerminalService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/liveSchedule")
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
    public ResponseEntity<PostResponseStatus> resister(LiveScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        liveScheduleService.addSchedule(dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/calender")
    public ModelAndView getList() {
        ModelAndView modelAndView = new ModelAndView("liveSchedule/calender");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<StreamingDTO> streamingList = streamingService.getAllTtsDTO();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("streamingList", streamingList);

        return modelAndView;
    }

    @GetMapping("/scheduleList")
    @ResponseBody
    public LiveScheduleDTO getScheduleList(String title){
        LiveScheduleDTO scheduleList = liveScheduleService.getFindName(title);
        StreamingDTO streaming = streamingService.getStreaming(scheduleList.getStreamingId());
        scheduleList.setStreamingName(streaming.getName());

        return scheduleList;
    }

    @GetMapping("/calenderList")
    @ResponseBody
    public List<LiveSchedule> getMonthPlan() {
        ModelAndView modelAndView = new ModelAndView("liveSchedule/calenderList");
        List<LiveSchedule> listAll = liveScheduleService.getFindAll();
        JSONArray jsonArr = new JSONArray();
        Map<String, Object> calenderList = new HashMap<>();

        for (int i = 0; i < listAll.size(); i++) {
            calenderList.put("title", listAll.get(i).getName());
            calenderList.put("start", listAll.get(i).getStartDate());
            calenderList.put("end", listAll.get(i).getEndDate());
            calenderList.put("color", listAll.get(i).getColor());

            JSONObject jsonObj = new JSONObject(calenderList);
            jsonArr.add(jsonObj);
        }

        return jsonArr;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(LiveScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;

        liveScheduleService.addSchedule(dto);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/updateSchedule/{title}")
    public ResponseEntity<PostResponseStatus> updateSchedule(@PathVariable String title, LiveScheduleDTO liveScheduleDTO) {
        PostResponseStatus result = PostResponseStatus.OK;
        LiveScheduleDTO liveScheduleList = liveScheduleService.getFindName(title);

        liveScheduleDTO.setId(liveScheduleList.getId());
        liveScheduleDTO.setStreamingId(liveScheduleList.getStreamingId());
        liveScheduleDTO.setIsSucceed(liveScheduleList.getIsSucceed());
        liveScheduleDTO.setTerminalGroupId(liveScheduleList.getTerminalGroupId());

        liveScheduleService.updateLiveSchedule(liveScheduleDTO);

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/deleteSchedule/{title}")
    public ResponseEntity<PostResponseStatus> deleteSchedule(@PathVariable String title) {
        PostResponseStatus result = PostResponseStatus.OK;
        LiveScheduleDTO scheduleList = liveScheduleService.getFindName(title);
        liveScheduleService.deleteByLiveSchedule(scheduleList.getId());

        return ResponseEntity.ok(result);
    }
}
