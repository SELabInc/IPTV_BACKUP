package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.ScheduleDTO;
import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;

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

    @GetMapping("/calenderList")
    @ResponseBody
    public List<Schedule> monthPlan() {

        List<Schedule> listAll = scheduleService.getFindAll();
        JSONObject jsonObj = new JSONObject();
        JSONArray jsonArr = new JSONArray();
        HashMap<String, Object> hash = new HashMap<>();

        for (int i = 0; i < listAll.size(); i++) {
            hash.put("title", listAll.get(i).getName());
            hash.put("start", listAll.get(i).getStartDate());
            hash.put("end", listAll.get(i).getEndDate());

            jsonObj = new JSONObject(hash);
            jsonArr.add(jsonObj);
        }

        return jsonArr;
    }

    @GetMapping("/addCalender")
    public Model modalCalenderEvent(Model model) throws Exception {

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.KOREA);

//        for (int i = 0; i < param.size(); i++) {
//            String name = (String) param.get(i).get("title");
//            String startDateString = (String) param.get(i).get("start");
//            String endDateString = (String) param.get(i).get("end");
//
//            LocalDateTime startDate = LocalDateTime.parse(startDateString, dateTimeFormatter);
//            LocalDateTime endDate = LocalDateTime.parse(endDateString, dateTimeFormatter);
//
//            ScheduleDTO dto = ScheduleDTO.builder()
//                            .name(name)
//                            .startDateEntityData(startDate)
//                            .endDateEntityData(endDate)
//                            .registerDate(LocalDateTime.now())
//                            .build();
//
//            scheduleService.addSchedule(dto);
//        }
        return model;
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

    @GetMapping("/addData")
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("schedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);
        return modelAndView;
    }

    @PostMapping("/addData")
    public ResponseEntity<PostResponseStatus> resisterSchedule(ScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        scheduleService.addSchedule(dto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
