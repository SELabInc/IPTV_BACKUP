package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.MP3Schedule;
import com.selab.iptv.service.ContentService;
import com.selab.iptv.service.Mp3ScheduleService;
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

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/mp3Schedule")
@RequiredArgsConstructor
public class Mp3SchedulerController {
    private final Mp3ScheduleService mp3SchedulerService;
    private final TerminalService terminalGroupService;
    private final ContentService contentService;

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                String searchKeyword) {
        ModelAndView modelAndView = new ModelAndView("mp3Schedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<Mp3ScheduleDTO> schedulePage = mp3SchedulerService.getAllScheduleList(pageable);
        Paginate paginate = new Paginate(schedulePage.getNumber(), schedulePage.getTotalPages());

        if(searchKeyword == null){
            schedulePage = mp3SchedulerService.getAllScheduleList(pageable);
        }else {
            schedulePage = mp3SchedulerService.getScheduleSearchList(searchKeyword, pageable);
        }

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

    @GetMapping("/calender")
    public ModelAndView getList() {
        ModelAndView modelAndView = new ModelAndView("mp3Schedule/calender");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<ContentDTO> mp3ContentList = contentService.getMp3TypeContentDto();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("mp3ContentList", mp3ContentList);

        return modelAndView;
    }

    @GetMapping("/calenderList")
    @ResponseBody
    public List<MP3Schedule> getMonthPlan(String terminalGroup) {
        List<Long> terminalList = Optional.ofNullable(terminalGroup)
                .map(group -> Arrays.stream(group.split(","))
                        .map(Long::parseLong)
                        .collect(Collectors.toList()))
                .orElse(Collections.emptyList());

        List<MP3Schedule> listAll = mp3SchedulerService.getTerminalGroups(terminalList);

        JSONArray jsonArr = new JSONArray();
        for (MP3Schedule schedule : listAll) {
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

    @GetMapping("/addData")
    public ModelAndView resister() {
        ModelAndView modelAndView = new ModelAndView("mp3Schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<ContentDTO> mp3ContentList = contentService.getMp3TypeContentDto();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("mp3ContentList", mp3ContentList);
        return modelAndView;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(Mp3ScheduleDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;

        mp3SchedulerService.addSchedule(dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/scheduleList")
    @ResponseBody
    public Mp3ScheduleDTO getScheduleList(String title) {
        Map<String, Object> resultMap = mp3SchedulerService.getFindName(title);
        Mp3ScheduleDTO mp3scheduleList = (Mp3ScheduleDTO) resultMap.get("mp3ScheduleDTO");
        ContentDTO contents = contentService.getContentData(mp3scheduleList.getMp3Id());
        mp3scheduleList.setMp3Name(contents.getFileName());
        mp3scheduleList.setTerminalGroupName((List<String>) resultMap.get("terminalGroupName"));

        return mp3scheduleList;
    }

    @PostMapping("/updateSchedule/{title}")
    public ResponseEntity<PostResponseStatus> updateSchedule(@PathVariable String title, Mp3ScheduleDTO mp3ScheduleDTO) {
        mp3SchedulerService.updateMp3Schedule(title, mp3ScheduleDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteSchedule/{title}")
    public ResponseEntity<PostResponseStatus> deleteSchedule(@PathVariable String title) {
        Map<String, Object> resultMap = mp3SchedulerService.getFindName(title);
        if (resultMap.containsKey("mp3ScheduleDTO")) {
            mp3SchedulerService.deleteByMp3Schedule(((Mp3ScheduleDTO) resultMap.get("mp3ScheduleDTO")).getId());
            return ResponseEntity.ok(PostResponseStatus.OK);
        }
        return ResponseEntity.ok(PostResponseStatus.FAILED);
    }
}
