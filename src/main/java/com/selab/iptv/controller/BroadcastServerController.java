package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.entity.BroadcastServer;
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
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/broadcastServer")
public class BroadcastServerController {
    // 방송 서버는 하나뿐이고 최초등록 이후에는 수정만 가능하도록 변경
    private final BroadcastServerService broadcastServerService;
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
    public ModelAndView broadcastDataAdd() {
        ModelAndView modelAndView = null;
        BroadcastServerDTO serverData = broadcastServerService.getServerData();
        if(serverData.getId() == null){
            modelAndView = new ModelAndView("broadcastServer/add");
        }else{
            modelAndView = new ModelAndView("broadcastServer/management");
            Optional<BroadcastServer> broadcastServer = broadcastServerService.getBroadcastServer(serverData.getId());
            modelAndView.addObject("pageData", broadcastServer);
        }
        return modelAndView;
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

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> updateData(@PathVariable long id, @Valid BroadcastServerDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            broadcastServerService.updateBroadcastServerData(id,dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
