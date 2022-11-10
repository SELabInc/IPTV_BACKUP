package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.AudioControlUnitDTO;
import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.AudioControlUnit;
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
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @GetMapping("/management/{id}")
    public ModelAndView getModify(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("broadcastServer/management");
        Optional<BroadcastServer> broadcastServer = Optional.ofNullable(broadcastServerService.getBroadcastServer(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", broadcastServer);
        return modelAndView;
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

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteAcu(@PathVariable long id) {
        broadcastServerService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
