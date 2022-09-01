package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.model.entity.TerminalGroup;
import com.selab.iptv.model.entity.User;
import com.selab.iptv.model.entity.UserGroup;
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
    public void update(long id, TerminalDTO dto) {
        Optional<Terminal> terminalOptional = terminalRepository.findById(id);
        if (terminalOptional.isPresent()) {
            Terminal terminal = terminalOptional.get();
            terminal.setName(dto.getName());
            terminal.setIp(dto.getIp());
            terminal.setGateway(dto.getGateway());
            terminal.setDescription(dto.getDescription());
            terminal.setSubNetMask(dto.getSubNetMask());
            terminal.setMac(dto.getMac());
            terminalRepository.save(terminal);
        } else {
            log.error(String.format(" update fail: terminal(id:%s) not found", id));
        }
    }

    @Override
    public void remove(long id) {
        terminalRepository.deleteById(id);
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

    @Override
    public void updateGroup(long id, String name, String description) {
        Optional<TerminalGroup> group = terminalGroupRepository.findById(id);
        if (group.isPresent()) {
            TerminalGroup terminalGroup = group.get();
            terminalGroup.setName(name);
            terminalGroup.setDescription(description);
            terminalGroupRepository.save(terminalGroup);
        } else {
            log.error(String.format(" update fail: terminal(id:%s) not found", id));
        }
    }

    @Override
    public void removeGroup(long id) {
        terminalGroupRepository.deleteById(id);
    }
}
