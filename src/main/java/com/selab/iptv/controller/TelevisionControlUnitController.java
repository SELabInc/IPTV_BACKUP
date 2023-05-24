package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.*;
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
    public List<Tv> getTvModels(String brand) {
        List<Tv> resultValue = tvService.getTvModelList(brand);
        return resultValue;
    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                String searchKeyword) {

        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/list");

        Page<TelevisionControlUnit> pageData = televisionControlUnitService.getAllTelevisionControlUnitList(pageable); //엔티티 확인하기
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        if(searchKeyword == null){
            pageData = televisionControlUnitService.getAllTelevisionControlUnitList(pageable);
        }else {
            pageData = televisionControlUnitService.getTelevisionSearchList(searchKeyword, pageable);
        }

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
        List<TelevisionControlUnitGroup> tcuGroups = televisionControlUnitService.getAllTelevisionControlUnitGroupList();
        List<Tv> tvList = tvService.getTvList();
        modelAndView.addObject("pageData", tcu);
        modelAndView.addObject("groups", tcuGroups);
        modelAndView.addObject("tvList", tvList);
        return modelAndView;
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> putTcuData(@PathVariable long id, @Valid TelevisionControlUnitDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            televisionControlUnitService.update(id, dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> tcuData(TelevisionControlUnitDTO pram) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            televisionControlUnitService.addTelevisionControlUnitData(pram);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteTcu(@PathVariable long id) {
        televisionControlUnitService.removeTelevisionControlUnit(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (televisionControlUnitService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }


    /*television group */

    @GetMapping("/managementGroup/{id}")
    public ModelAndView getModifyGroup(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/managementGroup");
        List<TelevisionControlUnitDTO> tcuList = televisionControlUnitService.getAllTcuList(id);
        List<TelevisionControlUnitDTO> tcuNoneGroup = televisionControlUnitService.getAllTcuList(1);
        Optional<TelevisionControlUnitGroup> tcuGroup = Optional.ofNullable(televisionControlUnitService.getTelevisionControlUnitGroup(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", tcuGroup);
        modelAndView.addObject("tcuList", tcuList);
        modelAndView.addObject("none", tcuNoneGroup);
        return modelAndView;
    }

    @PostMapping("/updateGroup")
    public String updateGroup(UpdateTelevisionControlUnitGroupDTO dto) {
            televisionControlUnitService.updateGroup(dto.getId(),televisionControlUnitService.getAddedData(dto),televisionControlUnitService.getExcludedData(dto));
            televisionControlUnitService.updateGroupInfo(dto);

        return "redirect:/televisionControlUnit/managementGroup/"+dto.getId();
    }

    @GetMapping("/groupList")
    public ModelAndView getGroupList(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size,
                                     String searchKeyword) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/groupList");

        Page<TelevisionControlUnitGroupDTO> pageData = televisionControlUnitService.getAllTelevisionControlUnitGroupList(pageable);
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        if(searchKeyword == null){
            pageData = televisionControlUnitService.getAllTelevisionControlUnitGroupList(pageable);
        }else {
            pageData = televisionControlUnitService.getTelevisionGroupSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @PostMapping("/registerGroup")
    @ResponseBody
    public ResponseEntity<PostResponseStatus> tcuGroupData(TelevisionControlUnitGroupDTO tcuDto) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            long newGroupId = televisionControlUnitService.addTelevisionControlUnitDataGroup(tcuDto);
            televisionControlUnitService.setGroup(tcuDto.getTelevisionControlUnitList(),newGroupId);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }


    @DeleteMapping("/groupDelete/{id}")
    public ResponseEntity<PostResponseStatus> deleteTcuGroup(@PathVariable long id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(televisionControlUnitService.getTelevisionControlUnitGroup(id).isEmpty()) {
            resultValue = PostResponseStatus.FAILED;
        }
        List<Long> tcuIds = televisionControlUnitService.getAllTcuList(id).stream()
                .map(TelevisionControlUnitDTO::getId)
                .collect(Collectors.toList());
        televisionControlUnitService.updateDeletedGroup(tcuIds);
        televisionControlUnitService.deleteGroupById(id);
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/checkGroup")
    @ResponseBody
    public PostResponseStatus checkGroupName(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (televisionControlUnitService.isExistGroup(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/addGroup")
    public ModelAndView groupDataFormAdd() {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/addGroup");
        List<TelevisionControlUnitDTO> none = televisionControlUnitService.getAllTcuList(1L);
        modelAndView.addObject("none", none);
        return  modelAndView;
    }
}
