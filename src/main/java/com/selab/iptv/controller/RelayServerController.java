package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.RelayServerDTO;
import com.selab.iptv.model.entity.RelayServer;
import com.selab.iptv.service.RelayServerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/relayServer")
public class RelayServerController {
    // 릴레이 서버는 하나뿐이고 최초등록 이후에는 수정만 할 수 있도록 변경
    private final RelayServerService relayServerService;

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(relayServerService.isExist(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/add")
    public ModelAndView relayServerPage() {
        ModelAndView modelAndView;
        RelayServerDTO serverData = relayServerService.getRelayServerData();
        if(serverData.getId() == null){
            modelAndView = new ModelAndView("relayServer/add");
        }else{
            modelAndView = new ModelAndView("relayServer/management");
            Optional<RelayServer> relayServer = relayServerService.getRelayServer(serverData.getId());
            modelAndView.addObject("pageData", relayServer);
        }
        return modelAndView;
    }
    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> relayServerData(RelayServerDTO dto) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            relayServerService.addData(dto);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> updateData(@PathVariable long id, @Valid RelayServerDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            relayServerService.updateData(id,dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteAcu(@PathVariable long id) {
        relayServerService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
