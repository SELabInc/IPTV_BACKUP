package com.selab.iptv.controller;

import com.selab.iptv.exception.UserPasswordValidationException;
import com.selab.iptv.model.bean.FileServerDTO;
import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.entity.FileServer;
import com.selab.iptv.service.FileServerService;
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
@RequestMapping("/fileServer")
public class FileServerController {
    // 파일서버는 하나뿐이고 최초등록 이후에는 수정만 할수있도록 로직 변경
    private final FileServerService fileServerService;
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
    public ModelAndView getDataAdd() {
        ModelAndView modelAndView;
        FileServerDTO serverData = fileServerService.getServerData();
        if(serverData.getId() == null){
            modelAndView = new ModelAndView("fileServer/add");
        }else{
            modelAndView = new ModelAndView("fileServer/management");
            Optional<FileServer> fileServer = fileServerService.getFileServer(serverData.getId());
            modelAndView.addObject("pageData", fileServer);
        }
        return modelAndView;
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

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<String> deleteAcu(@PathVariable long id) {
        fileServerService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
