package com.selab.iptv.service.impl;

import com.selab.iptv.repository.TerminalRepository;
import com.selab.iptv.service.TerminalService;
import org.springframework.transaction.annotation.Transactional;

public class TerminalServiceImpl implements TerminalService {

    private TerminalRepository terminalRepository;

    public TerminalServiceImpl(TerminalRepository terminalRepository) {
        this.terminalRepository = terminalRepository;
    }

    @Override
    public boolean isExist(String name) {
        return terminalRepository.findByName(name).isPresent();
    }
}
