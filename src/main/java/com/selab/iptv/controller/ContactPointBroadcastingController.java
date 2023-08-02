package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/contactPointBroadcasting")
public class ContactPointBroadcastingController {

    private final PointOfContactService pointOfContactService;
    private final TerminalService terminalService;
    private final TemplateService templateService;
    private final ContentService contentService;
    private final StreamingService streamingService;
    private final TtsService ttsService;

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                String searchKeyword) {
        ModelAndView modelAndView = new ModelAndView("contactPointBroadcasting/list");
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        Page<PointOfContactDTO> broadcastingList = pointOfContactService.getAllBroadCasting(pageable);
        Paginate paginate = new Paginate(broadcastingList.getNumber(), broadcastingList.getTotalPages());

        if (searchKeyword == null) {
            broadcastingList = pointOfContactService.getFindAll(pageable);
        } else {
            broadcastingList = pointOfContactService.getSearchBroadCasting(searchKeyword, pageable);
        }

        List<TerminalGroupDTO> terminalGroupList = terminalService.getAllTerminalGroupDto();
        List<TemplateDataDTO> templateList = templateService.getTemplateDTOList();
        List<ContentDTO> mp3ContentList = contentService.getMp3TypeContentDto();
        List<StreamingDTO> streamingList = streamingService.getAllTtsDTO();
        Page<TtsDTO> ttsList = ttsService.getAllTtsList(pageable);

        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("ttsList", ttsList);
        modelAndView.addObject("mp3ContentList", mp3ContentList);
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        modelAndView.addObject("templateList", templateList);
        modelAndView.addObject("broadcastingList", broadcastingList);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> resisterBroadcasting(PointOfContactDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        pointOfContactService.add(dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus nameCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (pointOfContactService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/checkSerialPort")
    @ResponseBody
    public PostResponseStatus serialPortCheck(String serialPort) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (pointOfContactService.isExistSerialPort(serialPort)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/selectList")
    @ResponseBody
    public PointOfContactDTO getScheduleList(Long id) {
        return pointOfContactService.getId(id);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<PostResponseStatus> update(@PathVariable Long id, PointOfContactDTO pointOfContactDTO) {
        pointOfContactService.update(id, pointOfContactDTO);
        return ResponseEntity.noContent().build();
    }

    @PostMapping ("/delete/{id}")
    public ResponseEntity<PostResponseStatus> delete(@PathVariable Long id) {
        PointOfContactDTO selectList = pointOfContactService.getId(id);
        if (selectList != null) {
            pointOfContactService.delete(selectList.getId());
            return ResponseEntity.ok(PostResponseStatus.OK);
        }
        return ResponseEntity.ok(PostResponseStatus.FAILED);
    }
}
