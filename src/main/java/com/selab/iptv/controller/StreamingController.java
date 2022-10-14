package com.selab.iptv.controller;


import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.StreamingDTO;
import com.selab.iptv.service.StreamingService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/streaming")
public class StreamingController {

    @GetMapping("/check")
    public ResponseEntity<PostResponseStatus> check(String name) {
        if (streamingService.isExist(name)) {
            return new ResponseEntity<>(PostResponseStatus.ID_DUPLICATED, HttpStatus.OK);
        }
        ;

        return new ResponseEntity<>(PostResponseStatus.OK, HttpStatus.OK);
    }


    private final StreamingService streamingService;

    @GetMapping("/list")
    public String list(@PageableDefault(size = 10, sort = "registerDate", direction = Sort.Direction.DESC) Pageable pageable, Model model){
        Page<StreamingDTO> StreamingPageList = streamingService.getAllStreamingPageList(pageable);
        Paginate paginate = new Paginate(StreamingPageList.getNumber(), StreamingPageList.getTotalPages());
        model.addAttribute("streamingList", StreamingPageList);
        model.addAttribute("paginate", paginate);
        return "streaming/list";
    };

    @GetMapping("/add")
    public String resister(){
        return "streaming/add";
    };

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> resister(@Valid StreamingDTO stringDTO, BindingResult bindingResult) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            if (bindingResult.hasErrors()) {
                resultValue = PostResponseStatus.FAILED;
                return new ResponseEntity<>(resultValue, HttpStatus.BAD_REQUEST);
            }
            streamingService.resister(stringDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    };

    @GetMapping("/management/{id}")
    public String getStreaming(@PathVariable long id, Model model){
        StreamingDTO streamingDTO = streamingService.getStreaming(id);
        model.addAttribute("streaming", streamingDTO);
        return "streaming/management";
    };

    @ResponseBody
    @PatchMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> resister(@PathVariable long id, @Valid StreamingDTO streamingDTO, BindingResult bindingResult) {

        PostResponseStatus resultValue = PostResponseStatus.OK;

        try {
            if (bindingResult.hasErrors()) {
                resultValue = PostResponseStatus.FAILED;
                return new ResponseEntity<>(resultValue, HttpStatus.BAD_REQUEST);
            }
            streamingDTO.setId(id);
            streamingService.update(streamingDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }

        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    };

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> resister(@PathVariable long id){

        try {
            streamingService.delete(id);
        } catch (Exception e) {
            return new ResponseEntity<>(PostResponseStatus.FAILED, HttpStatus.OK);
        }
        return new ResponseEntity<>(PostResponseStatus.OK, HttpStatus.OK);
    };


}
