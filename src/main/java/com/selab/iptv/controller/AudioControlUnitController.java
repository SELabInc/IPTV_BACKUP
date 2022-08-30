package com.selab.iptv.controller;

import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.model.entity.TelevisionControlUnit;
import com.selab.iptv.service.AudioControlUnitService;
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
                        @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("audioControlUnit/list");

        Page<AudioControlUnit> pageData = audioControlUnitService.geAudioControlUnitList(pageable);

        Paginate paginate = new Paginate(pageData.getNumber(), pageData.getTotalPages());

        modelAndView.addObject("pageData", pageData);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("televisionControlUnit/management");
        Optional<AudioControlUnit> acu = Optional.ofNullable(audioControlUnitService.getAudioControlUnit(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", acu);
        return modelAndView;
    }

}
