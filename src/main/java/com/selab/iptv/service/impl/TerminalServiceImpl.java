package com.selab.iptv.service.impl;

import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.repository.TerminalRepository;
import com.selab.iptv.service.TerminalService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TerminalServiceImpl implements TerminalService {

    private TerminalRepository terminalRepository;

    public TerminalServiceImpl(TerminalRepository terminalRepository) {
        this.terminalRepository = terminalRepository;
    }

    @Override
    public boolean isExist(String name) {
        return terminalRepository.findByName(name).isPresent();
    }

    @Override
    public Page<Terminal> getAllTerminalList(Pageable pageable) {
        return terminalRepository.findAllBy(pageable);
    }
}
