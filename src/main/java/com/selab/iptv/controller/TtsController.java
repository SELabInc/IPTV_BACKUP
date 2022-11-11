package com.selab.iptv.controller;


import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TtsDTO;
import com.selab.iptv.service.TtsService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;


@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/tts")
public class TtsController {

    private final TtsService ttsService;

    @GetMapping("/check")
    public ResponseEntity<PostResponseStatus> check(String name) {
        if (ttsService.isExist(name)) {
            return new ResponseEntity<>(PostResponseStatus.ID_DUPLICATED, HttpStatus.OK);
        }

        return new ResponseEntity<>(PostResponseStatus.OK, HttpStatus.OK);
    }

    @GetMapping("/add")
    public void add() {
    }

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> add(@Valid TtsDTO ttsDTO, BindingResult bindingResult) {
        PostResponseStatus resultValue = PostResponseStatus.OK;

        try {
            if (bindingResult.hasErrors()) {
                resultValue = PostResponseStatus.FAILED;
                return new ResponseEntity<>(resultValue, HttpStatus.BAD_REQUEST);
            }
            ttsService.add(ttsDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/list")
    public ModelAndView list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("tts/list");

        Page<TtsDTO> ttsList = ttsService.list(pageable);
        Paginate paginate = new Paginate(ttsList.getNumber(), ttsList.getTotalPages());

        modelAndView.addObject("paginate", paginate);
        modelAndView.addObject("ttsList", ttsList);

        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getTts(@PathVariable Long id) {
        ModelAndView modelAndView = new ModelAndView("tts/management");
        TtsDTO ttsDTO = ttsService.getTts(id);
        modelAndView.addObject("tts", ttsDTO);
        return modelAndView;
    }

    @PatchMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> update(@PathVariable Long id, @Valid TtsDTO ttsDTO, BindingResult bindingResult) {
        PostResponseStatus resultValue = PostResponseStatus.OK;

        try {
            if (bindingResult.hasErrors()) {
                resultValue = PostResponseStatus.FAILED;
                return new ResponseEntity<>(resultValue, HttpStatus.BAD_REQUEST);
            }
            ttsDTO.setId(id);
            ttsService.update(ttsDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }

        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }


    @DeleteMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> delete(@PathVariable Long id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;

        try {
            ttsService.delete(id);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }

        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

}
