package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.Schedule;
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

    @GetMapping("/calender")
    public ModelAndView getList() {
        ModelAndView modelAndView = new ModelAndView("schedule/calender");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);

        return modelAndView;
    }

    @GetMapping("/scheduleList")
    @ResponseBody
    public ScheduleDTO getScheduleList(String title){
        ScheduleDTO scheduleList = scheduleService.getFindName(title);
        return scheduleList;
    }

    @GetMapping("/calenderList")
    @ResponseBody
    public List<Schedule> getMonthPlan() {
        ModelAndView modelAndView = new ModelAndView("schedule/calenderList");
        List<Schedule> listAll = scheduleService.getFindAll();
        JSONObject jsonObj = new JSONObject();
        JSONArray jsonArr = new JSONArray();
        Map<String, Object> calenderList = new HashMap<>();

        for (int i = 0; i < listAll.size(); i++) {
            calenderList.put("title", listAll.get(i).getName());
            calenderList.put("start", listAll.get(i).getStartDate());
            calenderList.put("end", listAll.get(i).getEndDate());
            calenderList.put("color", listAll.get(i).getColor());

            jsonObj = new JSONObject(calenderList);
            jsonArr.add(jsonObj);
        }

        return jsonArr;
    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "10") int size) {
        ModelAndView modelAndView = new ModelAndView("schedule/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<ScheduleDTO> schedulePage = scheduleService.getAllScheduleList(pageable);
        Paginate paginate = new Paginate(schedulePage.getNumber(), schedulePage.getTotalPages());

        modelAndView.addObject("scheduleList", schedulePage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @GetMapping("/addSchedule")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);
        return modelAndView;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(ScheduleDTO dto){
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

        scheduleService.updateSchedule(scheduleDTO);

        return ResponseEntity.ok(result);
    }
}
