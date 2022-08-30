package com.selab.iptv.service.impl;

import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.repository.TerminalGroupRepository;
import com.selab.iptv.repository.TerminalRepository;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Slf4j
@Service
@RequiredArgsConstructor
public class TerminalServiceImpl implements TerminalService {

    private final TerminalRepository terminalRepository;
    private final TerminalGroupRepository terminalGroupRepository;

    @Override
    public boolean isExist(String name) {
        return terminalRepository.findByName(name).isPresent();
    }

    @Override
    public Page<Terminal> getAllTerminalList(Pageable pageable) {
        return terminalRepository.findAllBy(pageable);
    }

    @Override
    public Page<TerminalGroup> getAllTerminalGroupList(Pageable pageable) {
        Page<TerminalGroup> pageData = terminalGroupRepository.findAllBy(pageable);
        return pageData.isEmpty() ? Page.empty() : pageData;
    }
}
