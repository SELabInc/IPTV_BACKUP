package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.TTSSchedule;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.TTSScheduleService;
import com.selab.iptv.service.TerminalService;
import com.selab.iptv.service.TtsService;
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

    @GetMapping("/calender")
    public ModelAndView getList() {
        ModelAndView modelAndView = new ModelAndView("ttsSchedule/calender");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TtsDTO> ttsList = ttsService.getAllTtsDTO();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("ttsList", ttsList);

        return modelAndView;
    }


    @GetMapping("/calenderList")
    @ResponseBody
    public List<TTSSchedule> getMonthPlan(String terminalGroup) {
        List<TTSSchedule> listAll =  Optional.ofNullable(terminalGroup)
                .map(group -> ttsScheduleService.getTerminalGroupList(Long.valueOf(group)))
                .orElseGet(() -> ttsScheduleService.getFindAll());

        JSONArray jsonArr = new JSONArray();
        for (TTSSchedule schedule : listAll) {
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
    public ModelAndView resister(){
        ModelAndView modelAndView = new ModelAndView("ttsSchedule/add");
        List<TerminalGroupDTO> terminalGroupList = terminalGroupService.getAllTerminalGroupDto();
        List<TtsDTO> ttsList = ttsService.getAllTtsDTO();

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("ttsList", ttsList);
        return modelAndView;
    }

    @PostMapping("/addSchedule")
    public ResponseEntity<PostResponseStatus> resisterSchedule(TTSScheduleDTO dto){
        PostResponseStatus result = PostResponseStatus.OK;
        ttsScheduleService.addTTSSchedule(dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/scheduleList")
    @ResponseBody
    public TTSScheduleDTO getScheduleList(String title){
        TTSScheduleDTO scheduleList = ttsScheduleService.getFindName(title);
        TtsDTO tts = ttsService.getTts(scheduleList.getTtsId());
        Optional<TerminalGroup> terminalGroupName = terminalGroupService.getTerminalGroupName(scheduleList.getTerminalGroup());
        scheduleList.setTtsName(tts.getName());
        scheduleList.setTerminalGroupName(terminalGroupName.get().getName());
        return scheduleList;
    }

    @PostMapping("/updateSchedule/{title}")
    public ResponseEntity<PostResponseStatus> updateSchedule(@PathVariable String title, TTSScheduleDTO ttsScheduleDTO) {
        PostResponseStatus result = PostResponseStatus.OK;
        TTSScheduleDTO ttsList = ttsScheduleService.getFindName(title);

        ttsScheduleDTO.setId(ttsList.getId());
        ttsScheduleDTO.setTtsId(ttsList.getTtsId());
        ttsScheduleDTO.setIsSucceed(ttsList.getIsSucceed());
        ttsScheduleDTO.setTerminalGroupId(ttsList.getTerminalGroupId());
        ttsScheduleDTO.setTerminalGroup(ttsList.getTerminalGroup());

        ttsScheduleService.updateTTSSchedule(ttsScheduleDTO);

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/deleteSchedule/{title}")
    public ResponseEntity<PostResponseStatus> deleteSchedule(@PathVariable String title) {
        PostResponseStatus result = PostResponseStatus.OK;
        TTSScheduleDTO scheduleList = ttsScheduleService.getFindName(title);
        ttsScheduleService.deleteByTTSSchedule(scheduleList.getId());

        return ResponseEntity.ok(result);
    }
}
