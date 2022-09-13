package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.TerminalService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/terminal")
@RequiredArgsConstructor
public class TerminalController {

    private final TerminalService terminalService;

    @GetMapping("/add")
    public void terminalDataFormAdd() {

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
                                        @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("terminal/list");

        Page<Terminal> terminalPage = terminalService.getAllTerminalList(pageable);
        Paginate paginate = new Paginate(terminalPage.getNumber(), terminalPage.getTotalPages());

        modelAndView.addObject("terminalPage", terminalPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("terminal/management");
        Optional<Terminal> terminal = Optional.ofNullable(terminalService.getTerminal(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", terminal);
        return modelAndView;
    }

    @GetMapping("/addGroup")
    public void terminalGroupDataFormAdd() {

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

    //    @ResponseBody
//    @PutMapping("/managementGroup/{id}")
//    public ResponseEntity<PostResponseStatus> updateTerminalGroup(@PathVariable long id, String description) {
//        PostResponseStatus result = PostResponseStatus.OK;
//        try {
//            terminalService.updateGroup(id, description);
//        } catch (UserPasswordValidationException e) {
//            result = PostResponseStatus.FAILED;
//        }
//        return new ResponseEntity<>(result, HttpStatus.OK);
//    }
    @PostMapping("/updateGroup")
    public String updateGroup(UpdateTerminalDTO dto) {
        terminalService.updateGroup(dto.getId(), terminalService.getAddedData(dto), terminalService.getExcludedData(dto));
        terminalService.updateGroupInfo(dto);

        return "redirect:/terminal/managementGroup/" + dto.getId();
    }

    @ResponseBody
    @DeleteMapping("/managementGroup/{id}")
    public ResponseEntity<String> deleteGroup(@PathVariable long id) {
        terminalService.removeGroup(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @GetMapping("/groupList")
    public ModelAndView getTerminalGroupList(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("terminal/groupList");

        Page<TerminalGroupDTO> pageData = terminalService.getAllTerminalGroupList(pageable);

        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());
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
    public ResponseEntity<PostResponseStatus> terminalGroupData(@RequestParam("name") String name, String description) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            terminalService.addTerminalGroupData(name, description);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

}
