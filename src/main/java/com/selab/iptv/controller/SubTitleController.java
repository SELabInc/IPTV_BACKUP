package com.selab.iptv.controller;

import com.selab.iptv.model.bean.PostResponseStatus;
import com.selab.iptv.model.bean.SubTitleDTO;
import com.selab.iptv.model.entity.SubTitle;
import com.selab.iptv.service.SubTitleService;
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
@Controller
@RequestMapping("/subtitle")
@RequiredArgsConstructor
public class SubTitleController {

    private final SubTitleService subTitleService;

    @GetMapping("/check")
    public ResponseEntity<PostResponseStatus> check(String name){
        if(subTitleService.isExist(name)){
            return new ResponseEntity<>(PostResponseStatus.ID_DUPLICATED, HttpStatus.OK);
        }
        return new ResponseEntity<>(PostResponseStatus.OK, HttpStatus.OK);
    }

    @GetMapping("/add")
    public String subTitleAdd(){

        return "subTitle/add";
    }

    @GetMapping("/list")
    public String getSubTitleList(@PageableDefault(size = 10, sort = "registerDate", direction = Sort.Direction.DESC) Pageable pageable, Model model) {

        Page<SubTitle> subTitleList = subTitleService.getAllTitleList(pageable);
        Paginate paginate = new Paginate(subTitleList.getNumber(), subTitleList.getTotalPages());
        model.addAttribute("subTitlePageList", subTitleList);
        model.addAttribute("paginate", paginate);
        return "subTitle/list";
    }

    @PostMapping("/add")
    public ResponseEntity<PostResponseStatus> subTitleAdd(@Valid SubTitleDTO subTitleDTO, BindingResult bindingResult) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            if (bindingResult.hasErrors()) {
                resultValue = PostResponseStatus.FAILED;
                return new ResponseEntity<>(resultValue, HttpStatus.BAD_REQUEST);
            }
            subTitleService.register(subTitleDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }

        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @GetMapping("/management/{id}")
    public String getSubTitle(@PathVariable long id, Model model){
        SubTitleDTO subTitleDto = subTitleService.getSubTitle(id);
        model.addAttribute("subTitle", subTitleDto);
        return "subTitle/management";
    }

    @ResponseBody
    @PatchMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> patchSubTitle(@PathVariable long id, @Valid SubTitleDTO subTitleDTO, BindingResult bindingResult) {
        PostResponseStatus resultValue = PostResponseStatus.OK;

        try {

            if (bindingResult.hasErrors()) {
                return new ResponseEntity<>(PostResponseStatus.FAILED, HttpStatus.BAD_REQUEST);
            }
            subTitleDTO.setId(id);
            subTitleService.update(subTitleDTO);
        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

    @ResponseBody
    @DeleteMapping("/management/{id}")
    public ResponseEntity<PostResponseStatus> deleteSubTitle(@PathVariable long id){
        PostResponseStatus resultValue = PostResponseStatus.OK;
        try {
            subTitleService.delete(id);

        } catch (Exception e) {
            resultValue = PostResponseStatus.FAILED;
        }
        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }

}
