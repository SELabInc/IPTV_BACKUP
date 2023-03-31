package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TvDTO;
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
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Controller
@RequestMapping("/tv")
@RequiredArgsConstructor
public class TvController {

    private final TvService tvService;

    @GetMapping("/add")
    public void terminalDataFormAdd() {

    }
    @GetMapping("/list")
    public ModelAndView getTerminalList(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size,
                                        String searchKeyword) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("tv/list");

        Page<TvDTO> tvPage = tvService.getAllTvList(pageable);
        Paginate paginate = new Paginate(tvPage.getNumber(), tvPage.getTotalPages());

        if(searchKeyword == null){
            tvPage = tvService.getAllTvList(pageable);
        }else {
            tvPage = tvService.getTvSearchList(searchKeyword, pageable);
        }

        modelAndView.addObject("tvPage", tvPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("tv/management");
        TvDTO tvDTO = tvService.getTv(id);
        modelAndView.addObject("tv", tvDTO);
        return modelAndView;
    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> tvData(TvDTO tvDTO) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            tvService.registerTvData(tvDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(tvService.isExist(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @PostMapping("/update")
    public ResponseEntity<String> tvDataUpdate(TvDTO tvDTO) {
        try {
            tvService.updateTvData(tvDTO);
            return new ResponseEntity<>(
                    "update 성공",
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(
                    "update 실패" + e,
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<String> deleteGroup(@PathVariable("id") Long id) {

        List<Long> usingTvIds = tvService.getAllTcuList(id).stream().map(TelevisionControlUnitDTO::getId).collect(Collectors.toList());
        tvService.updateDeletedTcuTvId(usingTvIds);
        tvService.delete(id);
        return new ResponseEntity<>(id.toString(), HttpStatus.OK);
    }
}
