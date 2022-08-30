package com.selab.iptv.controller;

import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.service.TelevisionControlUnitService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/televisionControlUnit")
@RequiredArgsConstructor
public class TelevisionControlUnitController {

    private final TelevisionControlUnitService televisionControlUnitService;

    @GetMapping("/add")
    public void terminalDataFormAdd() {

    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/list");

        Page<TelevisionControlUnit> pageData = televisionControlUnitService.getAllTelevisionControlUnitList(pageable);
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;

    }
    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/management");
        Optional<TelevisionControlUnit> tcu = Optional.ofNullable(televisionControlUnitService.getTelevisionControlUnit(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", tcu);
        return modelAndView;
    }

    @GetMapping("/managementGroup/{id}")
    public ModelAndView getModifyGroup(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/managementGroup");
        Optional<TelevisionControlUnit> tcuGroup = Optional.ofNullable(televisionControlUnitService.getTelevisionControlUnit(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", tcuGroup);
        return modelAndView;
    }

    @GetMapping("/groupList")
    public ModelAndView getGroupList(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/groupList");


        Page<TelevisionControlUnitGroup> pageData = televisionControlUnitService.getAllTelevisionControlUnitGroupList(pageable);
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }



    @GetMapping("/addGroup")
    public void terminalGroupDataFormAdd() {

    }
}
