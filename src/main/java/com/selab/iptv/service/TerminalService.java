package com.selab.iptv.service;

import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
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
    Optional<Terminal> getTerminal(long id);
    Optional<TerminalGroup> getTerminalGroup(long id);
    void addTerminalGroupData(String name, String description);
    boolean isExistGroup(String name);
    void update(long id, TerminalDTO dto);
    void remove(long id);
    void updateGroup(long id, String description);
    void removeGroup(long id);
    List<TerminalDTO> getAllTerminalList(Long id);
}
