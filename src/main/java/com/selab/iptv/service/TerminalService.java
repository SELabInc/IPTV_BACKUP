package com.selab.iptv.service;

import com.selab.iptv.model.bean.*;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface TerminalService {
    boolean isExist(String name);
    Page<Terminal> getAllTerminalList(Pageable pageable);
    Page<TerminalGroupDTO> getAllTerminalGroupList(Pageable pageable);
    void addTerminalData(TerminalDTO pram);
    TerminalDTO getTerminal(long id);
    List<TerminalDTO> getAllTerminalList(Long id);
    void remove(long id);
    void update(long id, TerminalDTO dto);
    Page<Terminal> getTerminalSearchList(String searchKeyword, Pageable pageable);
    /*terminal group*/
    Optional<TerminalGroup> getTerminalGroup(long id);
    List<TerminalGroup> getTerminalGroupName(List<Long> id);
    List<TerminalGroupDTO> getAllTerminalGroupDto();
    long addTerminalGroupData(TerminalGroupDTO terminalGroupDTO);
    boolean isExistGroup(String name);
    void updateGroup(Long id, List<Long> addedData, List<Long> excludedData);
    void removeGroup(long id);
    void updateDeletedGroup(List<Long> Ids);
    List<Long> getAddedData(UpdateTerminalDTO updateTcuDto);
    List<Long> getExcludedData(UpdateTerminalDTO updateTcuDto);
    void updateGroupInfo(UpdateTerminalDTO dto);
    void deleteGroupById(Long id);
    List<TerminalGroup> getAllTerminalGroupList();
    void setGroup(List<Long> terminalList, Long groupId);
    Page<TerminalGroupDTO> getTerminalGroupSearchList(String searchKeyword, Pageable pageable);
}
