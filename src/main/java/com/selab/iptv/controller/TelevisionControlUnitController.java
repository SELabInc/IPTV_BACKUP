package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnitGroup;
import com.selab.iptv.model.entity.Tv;
import com.selab.iptv.service.TelevisionControlUnitService;
import com.selab.iptv.service.TvService;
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
@RequestMapping("/televisionControlUnit")
@RequiredArgsConstructor
public class TelevisionControlUnitController {

    private final TelevisionControlUnitService televisionControlUnitService;
    private final TvService tvService;

    @GetMapping("/add")
    public ModelAndView terminalDataFormAdd() {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/add");
        List<TelevisionControlUnitGroup> groupList = televisionControlUnitService.getAllTelevisionControlUnitGroupList();
        List<Tv> tvList = tvService.getTvList();

        modelAndView.addObject("groupList", groupList);
        modelAndView.addObject("tvList", tvList);
        return modelAndView;
    }

    @GetMapping("/tvBrand")
    @ResponseBody
    public List<Tv> getTvModels(String brand) {//수정
        List<Tv> resultValue = tvService.getTvModelList(brand);

        for(Tv t : resultValue){
            log.info("check {}",resultValue);
        }

        return resultValue;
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
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", tcu);
        return modelAndView;
    }

    @PostMapping("/register")
    @ResponseBody
    public ResponseEntity<PostResponseStatus> tcuData(@Valid TelevisionControlUnitDTO pram) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            televisionControlUnitService.addTelevisionControlUnitData(pram);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(televisionControlUnitService.isExist(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/managementGroup/{id}")
    public ModelAndView getModifyGroup(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/managementGroup");
        Optional<TelevisionControlUnitGroup> tcuGroup = Optional.ofNullable(televisionControlUnitService.getTelevisionControlUnitGroup(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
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

    @PostMapping("/registerGroup")
    @ResponseBody
    public ResponseEntity<PostResponseStatus> tcuGroupData(@RequestParam("name") String name, String description) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            televisionControlUnitService.addTelevisionControlUnitDataGroup(name,description);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/checkGroup")
    @ResponseBody
    public PostResponseStatus checkGroupName(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(televisionControlUnitService.isExistGroup(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/addGroup")
    public void terminalGroupDataFormAdd() {

    }
}
