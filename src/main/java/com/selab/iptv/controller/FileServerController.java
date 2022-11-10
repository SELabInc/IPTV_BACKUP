package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.BroadcastServerDTO;
import com.selab.iptv.model.bean.FileServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.entity.FileServer;
import com.selab.iptv.service.FileServerService;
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
@RequestMapping("/fileServer")
public class FileServerController {
    private final FileServerService fileServerService;
    @GetMapping("/list")
    public ModelAndView getServerList(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("fileServer/list");
        Page<FileServerDTO> fileServerPage = fileServerService.getAllBroadcastServerDTOList(pageable);
        Paginate paginate = new Paginate(fileServerPage.getNumber(), fileServerPage.getTotalPages());
        modelAndView.addObject("fileServerPage", fileServerPage);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/check")
    @ResponseBody
    public PostResponseStatus idCheck(String name) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(fileServerService.isExist(name)){
            resultValue = PostResponseStatus.ID_DUPLICATED;
        }
        return resultValue;
    }

    @GetMapping("/add")
    public void getDataAdd() {

    }

    @PostMapping("/register")
    public ResponseEntity<PostResponseStatus> insertFileServerData(FileServerDTO dto) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            fileServerService.addData(dto);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @ResponseBody
    @PutMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> updateData(@PathVariable long id, @Valid FileServerDTO dto) {
        PostResponseStatus result = PostResponseStatus.OK;
        try {
            fileServerService.updateFileServerData(id,dto);
        } catch (UserPasswordValidationException e) {
            result = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/management/{id}")
    public ModelAndView getData(@PathVariable long id) {
        ModelAndView modelAndView = new ModelAndView("fileServer/management");
        Optional<FileServer> fileServer = Optional.ofNullable(fileServerService.getFileServer(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("(id: %s) not exist", id))
        ));
        modelAndView.addObject("pageData", fileServer);
        return modelAndView;
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteAcu(@PathVariable long id) {
        fileServerService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
