package com.selab.iptv.controller;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.UserGroup;
import com.selab.iptv.service.UserGroupService;
import com.selab.iptv.service.UserService;
import com.selab.springbootblueprints.lib.commonutil.paginate.Paginate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/userGroup")
@RequiredArgsConstructor
public class UserGroupManagementController {

    private final UserService userService;
    private final UserGroupService userGroupService;

    @Value("${defaultUserGroup}")
    private Long defaultUserGroup;

    @GetMapping("/list")
    public ModelAndView getList( @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "registerDate");
        ModelAndView modelAndView = new ModelAndView("userGroupManagement/list");
        Page<UserGroupListDTO> userGroupList = userGroupService.findALL(pageable);

        Paginate paginate = new Paginate(userGroupList.getNumber(), userGroupList.getTotalPages());
        modelAndView.addObject("list",userGroupList);
        modelAndView.addObject("paginate", paginate);
        return modelAndView;
    }

    @GetMapping("/add")
    public ModelAndView getAdd() {
        ModelAndView modelAndView = new ModelAndView("userGroupManagement/add");
        List<UserForGroupDTO> users = userService.getAllUserList(defaultUserGroup);
        modelAndView.addObject("users", users);
        return modelAndView;
    }

    @GetMapping("/add/nameCheck")
    @ResponseBody
    public ResponseEntity<String> checkName(@RequestParam("groupName") String name) {
        if(userGroupService.checkName(name)){
            return new ResponseEntity<>(name, HttpStatus.OK);
        }else {
            return new ResponseEntity<>(name, HttpStatus.IM_USED);
        }
    }

    @PostMapping("/add")
    public String addGroup(UserGroupAddDTO userGroupAddDTO) {

        UserGroup userGroup = new UserGroup();
        userGroup.setName(userGroupAddDTO.getName());
        userGroup.setDescription(userGroupAddDTO.getDescription());
        Long groupId = userGroupService.addGroup(userGroup);

        userService.setUserGroup(userGroupAddDTO.getUserList(), groupId);

        return "redirect:/userGroup/list";
    }

    @GetMapping("/update/{id}")
    public ModelAndView getUpdate(@PathVariable(name = "id") Long id) {

        ModelAndView modelAndView = new ModelAndView("userGroupManagement/management");
        List<UserForGroupDTO> users = userService.getAllUserList(defaultUserGroup);
        modelAndView.addObject("users", users);
        UserGroupUpdateDTO userGroupUpdateDTO = userGroupService.getUserGroup(id);
        modelAndView.addObject("userGroup", userGroupUpdateDTO);
        return modelAndView;
    }

    @PostMapping("/update")
    public String updateGroup(UserGroupUpdateDTO userGroupUpdateDTO) {

        userService.updateGroup(userGroupUpdateDTO.getId(), userGroupService.getAddedUsers(userGroupUpdateDTO), userGroupService.getExcludedUsers(userGroupUpdateDTO));
        userGroupService.updateGroupInfo(userGroupUpdateDTO);

        return "redirect:/userGroup/update/"+userGroupUpdateDTO.getId();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<PostResponseStatus> deleteGroup(@PathVariable("id") Long id) {
        PostResponseStatus resultValue = PostResponseStatus.OK;
        if(!userGroupService.checkUserGroup(id)) {
            resultValue = PostResponseStatus.FAILED;
        }
        List<Long> userIds = userService.getAllUserList(id).stream()
                .map(UserForGroupDTO::getId)
                .collect(Collectors.toList());
        userService.updateDeletedGroup(userIds);
        userGroupService.deleteGroupById(id);

        return new ResponseEntity<>(resultValue, HttpStatus.OK);
    }
}
