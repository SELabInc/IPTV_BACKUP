package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TerminalDTO;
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

import java.util.Optional;

import static java.time.LocalDate.now;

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

    @Override
    public void addTerminalData(TerminalDTO pram) {
        Terminal terminal = new Terminal().builder()
                .name(pram.getName()).ip(pram.getIp()).gateway(pram.getGateway()).subNetMask(pram.getSubNetMask())
                .mac(pram.getMac()).mainServerId(pram.getMainServerId()).destServerId(pram.getDestServerId()).relayServerId(pram.getRelayServerId())
                .tcuGroupId(pram.getTcuGroupId()).acuId(pram.getAcuId()).registerDate(now().atStartOfDay()).description(pram.getDescription())
                .build();
        terminalRepository.save(terminal);
    }

    @Override
    public Optional<Terminal> getTerminal(long id) {
        return terminalRepository.findById(id);
    }

    @Override
    public Optional<TerminalGroup> getTerminalGroup(long id) {
        return terminalGroupRepository.findById(id);
    }

    @Override
    public void addTerminalGroupData(String name, String description) {
        TerminalGroup terminalGroup = new TerminalGroup().builder()
                .name(name).description(description).registerDate(now().atStartOfDay()).build();
        terminalGroupRepository.save(terminalGroup);
    }

    @Override
    public boolean isExistGroup(String name) {
        return terminalGroupRepository.findByName(name).isPresent();
    }
}
