package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.bean.UpdateTerminalDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.service.AudioControlUnitService;
import com.selab.iptv.service.TelevisionControlUnitService;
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
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/terminal")
@RequiredArgsConstructor
public class TerminalController {

    private final TerminalService terminalService;
    private final TelevisionControlUnitService televisionControlUnitService;
    private final AudioControlUnitService audioControlUnitService;

    @GetMapping("/add")
    public ModelAndView terminalDataFormAdd() {
        ModelAndView modelAndView = new ModelAndView("terminal/add");
    //todo tcu,auc 로직 추가
        List<TelevisionControlUnit> tcuList = televisionControlUnitService.getAllTelevisionControlUnitList();
        List<AudioControlUnit> acuList = audioControlUnitService.getAllAudioControlUnitList();
        List<TerminalGroup> terminalGroupList = terminalService.getAllTerminalGroupList();

        modelAndView.addObject("tcuList", tcuList);
        modelAndView.addObject("acuList", acuList);
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        return modelAndView;
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> updateTerminalData(@PathVariable long id, @Valid TerminalDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            terminalService.update(id, dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> delete(@PathVariable long id) {
        terminalService.remove(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> terminalData(TerminalDTO pram) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        //todo tcu,auc 로직 추가
        try {
            terminalService.addTerminalData(pram);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (terminalService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/list")
    public ModelAndView getTerminalList(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size,
                                        String searchKeyword) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC ,"registerDate");
        ModelAndView modelAndView = new ModelAndView("terminal/list");

        Page<Terminal> terminalPage = terminalService.getAllTerminalList(pageable);
        Paginate paginate = new Paginate(terminalPage.getNumber(), terminalPage.getTotalPages());

        if(searchKeyword == null){
            terminalPage = terminalService.getAllTerminalList(pageable);
        }else {
            terminalPage = terminalService.getTerminalSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("terminalPage", terminalPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("terminal/management");
        //todo 상세페이지, tcu, acu, terminal group select box 데이터 필요함, tcu 연관관계 추가 이후에 구현
        List<TerminalGroup> terminalGroupList = terminalService.getAllTerminalGroupList();
        List<AudioControlUnit> acuList = audioControlUnitService.getAllAudioControlUnitList();
        List<TelevisionControlUnit> tcuList = televisionControlUnitService.getAllTelevisionControlUnitList();

        TerminalDTO terminal = terminalService.getTerminal(id);
        modelAndView.addObject("pageData", terminal);
        modelAndView.addObject("tcuList", tcuList);
        modelAndView.addObject("acuList", acuList);
        modelAndView.addObject("terminalGroupList", terminalGroupList);
        return modelAndView;
    }

    /*
    * terminalGroup
    *  */

    @GetMapping("/addGroup")
    public ModelAndView terminalGroupDataFormAdd() {
        ModelAndView modelAndView = new ModelAndView("terminal/addGroup");
        List<TerminalDTO> none = terminalService.getAllTerminalList(1L);
        modelAndView.addObject("none", none);
        return  modelAndView;
    }
    @GetMapping("/managementGroup/{id}")
    public ModelAndView getModifyGroup(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("terminal/managementGroup");
        List<TerminalDTO> terminalList = terminalService.getAllTerminalList(id);
        List<TerminalDTO> terminalNoneGroup = terminalService.getAllTerminalList(1L);
        Optional<TerminalGroup> terminalGroup = Optional.ofNullable(terminalService.getTerminalGroup(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", terminalGroup);
        modelAndView.addObject("none", terminalNoneGroup);
        modelAndView.addObject("terminalList", terminalList);
        return modelAndView;
    }
    @PostMapping("/updateGroup")
    public String updateGroup(UpdateTerminalDTO dto) {
        terminalService.updateGroup(dto.getId(), terminalService.getAddedData(dto), terminalService.getExcludedData(dto));
        terminalService.updateGroupInfo(dto);

        return "redirect:/terminal/managementGroup/" + dto.getId();
    }

    @DeleteMapping("/groupDelete/{id}")
    public ResponseEntity<PostResponseStatus>  deleteGroup(@PathVariable long id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(terminalService.getTerminalGroup(id).isEmpty()) {
            resultValue = PostResponseStatus.FAILED;
        }
        List<Long> ids = terminalService.getAllTerminalList(id).stream()
                .map(TerminalDTO::getId)
                .collect(Collectors.toList());
        terminalService.updateDeletedGroup(ids);
        terminalService.deleteGroupById(id);
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }


    @GetMapping("/groupList")
    public ModelAndView getTerminalGroupList(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int size,
                                             String searchKeyword) {

        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC ,"registerDate");
        ModelAndView modelAndView = new ModelAndView("terminal/groupList");

        Page<TerminalGroupDTO> pageData = terminalService.getAllTerminalGroupList(pageable);
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        if(searchKeyword == null){
            pageData = terminalService.getAllTerminalGroupList(pageable);
        }else {
            pageData = terminalService.getTerminalGroupSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }


    @GetMapping("/checkGroup")
    @ResponseBody
    public PostResponseStatus checkGroupName(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (terminalService.isExistGroup(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @PostMapping("/registerGroup")
    @ResponseBody
    public ResponseEntity<PostResponseStatus> terminalGroupData(TerminalGroupDTO terminalGroupDTO) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            long newGroupId = terminalService.addTerminalGroupData(terminalGroupDTO);
            terminalService.setGroup(terminalGroupDTO.getTerminalList(),newGroupId);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

}
