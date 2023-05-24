package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.AudioControlUnitDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.service.AudioControlUnitService;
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
@RequestMapping("/audioControlUnit")
@RequiredArgsConstructor
public class AudioControlUnitController {

    private final AudioControlUnitService audioControlUnitService;

    @GetMapping("/add")
    public void audioControlUnitDataFormAdd() {

    }

    @GetMapping("/groupList")
    public void getGroupList() {

    }

    @GetMapping("/list")
    public ModelAndView getList(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                String searchKeyword) {

        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC,"registerDate");
        ModelAndView modelAndView = new ModelAndView("audioControlUnit/list");

        Page<AudioControlUnit> pageData = audioControlUnitService.geAudioControlUnitList(pageable);
        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        if(searchKeyword == null){
            pageData = audioControlUnitService.geAudioControlUnitList(pageable);
        }else {
            pageData = audioControlUnitService.getAudioControlSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("audioControlUnit/management");
        Optional<AudioControlUnit> acu = Optional.ofNullable(audioControlUnitService.getAudioControlUnit(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", acu);
        return modelAndView;
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> putTcuData(@PathVariable long id, @Valid AudioControlUnitDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            audioControlUnitService.updateAcuData(id, dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteAcu(@PathVariable long id) {
        List<Long> usingAcuIds = audioControlUnitService.getAllTerminalList(id).stream().map(TerminalDTO::getId).collect(Collectors.toList());
        audioControlUnitService.updateDeletedTerminalAcuId(usingAcuIds);
        audioControlUnitService.removeAcuData(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if (audioControlUnitService.isExist(name)) {
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> acuData(AudioControlUnitDTO pram) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            audioControlUnitService.addAcuData(pram);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }
}
