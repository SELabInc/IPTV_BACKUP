package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.Schedule;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.ScheduleService;
import com.selab.iptv.service.TemplateService;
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

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {
    private final TerminalService terminalGroupService;
    private final TemplateService templateService;
    private final ScheduleService scheduleService;

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus templateNameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (scheduleService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/scheduleList")
    @ResponseBody
    public ScheduleDTO getScheduleList(String title) {
        ScheduleDTO scheduleList = scheduleService.getFindName(title);
        Optional<TerminalGroup> terminalGroupName = terminalGroupService.getTerminalGroupName(scheduleList.getTerminalGroup());
        scheduleList.setTerminalGroupName(terminalGroupName.get().getName());
        return scheduleList;
    }

    @GetMapping("/calender")
    public ModelAndView getList() {
        ModelAndView modelAndView = new ModelAndView("schedule/calender");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);

        return modelAndView;
    }

    @GetMapping("/calenderList")
    @ResponseBody
    public List<Schedule> getMonthPlan(String terminalGroup) {
        List<Schedule> listAll = Optional.ofNullable(terminalGroup)
                .map(group -> scheduleService.getTerminalGroupList(Long.valueOf(group)))
                .orElseGet(() -> scheduleService.getFindAll());

        JSONArray jsonArr = new JSONArray();
        for (Schedule schedule : listAll) {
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

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                String searchKeyword) {
        ModelAndView modelAndView = new ModelAndView("schedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<ScheduleDTO> schedulePage = scheduleService.getAllScheduleList(pageable);
        Paginate paginate = new Paginate(schedulePage.getNumber(), schedulePage.getTotalPages());

        if(searchKeyword == null){
            schedulePage = scheduleService.getAllScheduleList(pageable);
        }else {
            schedulePage = scheduleService.getScheduleSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("scheduleList", schedulePage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @GetMapping("/addSchedule")
    public ModelAndView resister() {
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);
        return modelAndView;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(ScheduleDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        scheduleService.addSchedule(dto);

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/deleteSchedule/{title}")
    public ResponseEntity<PostResponseStatus> deleteSchedule(@PathVariable String title) {
        PostResponseStatus result = PostResponseStatus.OK;
        ScheduleDTO scheduleList = scheduleService.getFindName(title);
        scheduleService.deleteBySchedule(scheduleList.getId());

        return ResponseEntity.ok(result);
    }

    @PutMapping("/updateSchedule/{title}")
    public ResponseEntity<PostResponseStatus> updateSchedule(@PathVariable String title, ScheduleDTO scheduleDTO) {
        PostResponseStatus result = PostResponseStatus.OK;
        ScheduleDTO scheduleList = scheduleService.getFindName(title);

        scheduleDTO.setId(scheduleList.getId());
        scheduleDTO.setTemplateListId(scheduleList.getTemplateListId());
        scheduleDTO.setTerminalGroupId(scheduleList.getTerminalGroupId());
        scheduleDTO.setIsSucceed(scheduleList.getIsSucceed());
        scheduleDTO.setTerminalGroup(scheduleList.getTerminalGroup());

        scheduleService.updateSchedule(scheduleDTO);

        return ResponseEntity.ok(result);
    }
}
