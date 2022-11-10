package com.selab.iptv.controller;

import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.service.BroadcastServerService;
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

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/broadcastServer")
public class BroadcastServerController {

    private final BroadcastServerService broadcastServerService;

    @GetMapping("/list")
    public ModelAndView getServerList(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("broadcastServer/list");
        Page<BroadcastServerDTO> broadcastServerPage = broadcastServerService.getAllBroadcastServerDTOList(pageable);
        Paginate paginate = new Paginate(broadcastServerPage.getNumber(), broadcastServerPage.getTotalPages());
        modelAndView.addObject("broadcastServerPage", broadcastServerPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }
    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(broadcastServerService.isExist(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }
    @GetMapping("/add")
    public void broadcastDataAdd() {

    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> broadcastData(BroadcastServerDTO dto) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
        broadcastServerService.addData(dto);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }
}
