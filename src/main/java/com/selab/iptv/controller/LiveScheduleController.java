package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.LiveSchedule;
import com.selab.iptv.model.entity.TerminalGroup;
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

import java.util.List;
import java.util.Optional;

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
    public ModelAndView resister() {
        ModelAndView modelAndView = new ModelAndView("liveSchedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<StreamingDTO> streamingList = streamingService.getAllTtsDTO();
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("streamingList", streamingList);
        return modelAndView;
    }

    @PostMapping("/addData")
    public ResponseEntity<PostResponseStatus> resister(LiveScheduleDTO dto) {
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
    public LiveScheduleDTO getScheduleList(String title) {
        LiveScheduleDTO scheduleList = liveScheduleService.getFindName(title);
        StreamingDTO streaming = streamingService.getStreaming(scheduleList.getStreamingId());
        Optional<TerminalGroup> terminalGroupName = terminalGroupService.getTerminalGroupName(scheduleList.getTerminalGroup());
        scheduleList.setTerminalGroupName(terminalGroupName.get().getName());
        scheduleList.setStreamingName(streaming.getName());
        return scheduleList;
    }

    @GetMapping("/calenderList")
    @ResponseBody
    public List<LiveSchedule> getMonthPlan(String terminalGroup) {
        List<LiveSchedule> listAll = Optional.ofNullable(terminalGroup)
                .map(group -> liveScheduleService.getTerminalGroupList(Long.valueOf(group)))
                .orElseGet(() -> liveScheduleService.getFindAll());

        JSONArray jsonArr = new JSONArray();
        for (LiveSchedule schedule : listAll) {
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("title", schedule.getName());
            jsonObj.put("color", schedule.getColor());
            jsonObj.put("start", schedule.getStartDate());
            jsonObj.put("end", schedule.getEndDate());

            if (schedule.getDaysOfWeek() != null) {
                String[] daysOfWeekArray = schedule.getDaysOfWeek().split(",");
                JSONArray daysOfWeek = new JSONArray();
                for (String dayOfWeek : daysOfWeekArray) {
                    daysOfWeek.add(Integer.parseInt(dayOfWeek));
                }
                jsonObj.put("daysOfWeek", daysOfWeek);
                jsonObj.put("startRecur", String.valueOf(schedule.getStartDate()).substring(0, 10));
                jsonObj.put("endRecur", String.valueOf(schedule.getEndDate()).substring(0, 10));
                jsonObj.put("start", String.valueOf(schedule.getStartDate()).substring(11, 16));
                jsonObj.put("end", String.valueOf(schedule.getEndDate()).substring(11, 16));
            }

            jsonArr.add(jsonObj);
        }
        return jsonArr;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(LiveScheduleDTO dto) {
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
        liveScheduleDTO.setTerminalGroup(liveScheduleList.getTerminalGroup());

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
