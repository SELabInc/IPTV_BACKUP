package com.selab.iptv.controller;


import com.selab.iptv.model.entity.projection.UserPageableInfoVO;
import com.selab.iptv.service.UserService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/userManagement")
@RequiredArgsConstructor
public class IptvUserManagementController {

    private final UserService userService;

    @GetMapping("/table")
    public ModelAndView getUserTable(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        ModelAndView modelAndView = new ModelAndView("userManagement/management");
        Page<UserPageableInfoVO> userPage = userService.getAllUserList(pageable);
        Paginate paginate = new Paginate(userPage.getNumber(), userPage.getTotalPages());

        modelAndView.addObject("userPage", userPage);
        modelAndView.addObject("paginate", paginate);

        return modelAndView;
    }
}
