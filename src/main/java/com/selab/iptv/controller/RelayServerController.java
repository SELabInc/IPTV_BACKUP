package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.RelayServerDTO;
import com.selab.iptv.model.entity.BroadcastServer;
import com.selab.iptv.model.entity.RelayServer;
import com.selab.iptv.service.RelayServerService;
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
@RequestMapping("/relayServer")
public class RelayServerController {

    private final RelayServerService relayServerService;
    @GetMapping("/list")
    public ModelAndView getServerList(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("relayServer/list");
        Page<RelayServerDTO> relayServerPage = relayServerService.getAllRelayServerDTOList(pageable);
        Paginate paginate = new Paginate(relayServerPage.getNumber(), relayServerPage.getTotalPages());
        modelAndView.addObject("relayServerPage", relayServerPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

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
    public void relayServerPage() {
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

    @GetMapping("/management/{id}")
    public ModelAndView getData(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("relayServer/management");
        Optional<RelayServer> relayServer = Optional.ofNullable(relayServerService.getRelayServer(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", relayServer);
        return modelAndView;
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
