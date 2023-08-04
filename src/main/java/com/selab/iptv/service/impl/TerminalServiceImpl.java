package com.selab.iptv.service.impl;

import com.selab.iptv.exception.UserGroupNotFoundException;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.bean.TerminalGroupDTO;
import com.selab.iptv.model.bean.UpdateTerminalDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.TerminalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;


@Slf4j
@Service
@RequiredArgsConstructor
public class TerminalServiceImpl implements TerminalService {

    private final TerminalRepository terminalRepository;
    private final TerminalGroupRepository terminalGroupRepository;
    private final AudioControlUnitRepository audioControlUnitRepository;
    private final TelevisionControlUnitRepository televisionControlUnitRepository;

    @Override
    public boolean isExist(String name) {
        return terminalRepository.findByName(name).isPresent();
    }

    @Override
    public Page<Terminal> getAllTerminalList(Pageable pageable) {
        return terminalRepository.findAllBy(pageable);
    }

    @Override
    public Page<TerminalGroupDTO> getAllTerminalGroupList(Pageable pageable) {
        Page<TerminalGroup> groupList = terminalGroupRepository.findAllBy(pageable);
        return groupList.map(group -> new TerminalGroupDTO(group));
    }

    @Override
    public void addTerminalData(TerminalDTO pram) {
        Optional<AudioControlUnit> acu = audioControlUnitRepository.findById(pram.getAcuId());
//        Optional<TelevisionControlUnitGroup> tcuGroup = televisionControlUnitGroupRepository.findById(pram.getTcuId());
        Optional<TerminalGroup> terminalGroup = terminalGroupRepository.findById(pram.getTerminalGroupId());
        //todo tcu id 연관관계 추가 이후 로직 추가 예정
        Terminal terminal = new Terminal().builder()
                .name(pram.getName())
                .ip(pram.getIp())
                .gateWay(pram.getGateWay())
                .subNetMask(pram.getSubNetMask())
                .mac(pram.getMac())
                .mainServerId(pram.getMainServerId())
                .destServerId(pram.getDestServerId())
                .relayServerId(pram.getRelayServerId())
                .terminalGroup(terminalGroup.get())
                .registerDate(now())
                .description(pram.getDescription())
                .audioControlUnit(acu.get())
                .build();

        terminalRepository.save(terminal);
    }

    @Override
    @Transactional
    public void update(long id, TerminalDTO dto) {
        Optional<Terminal> terminalOptional = terminalRepository.findById(id);
        Optional<TerminalGroup> terminalGroupOptional = terminalGroupRepository.findById(dto.getTerminalGroupId());
        Optional<TelevisionControlUnit> tcuOptional = televisionControlUnitRepository.findById(dto.getTcuId());
        Optional<AudioControlUnit> acu = audioControlUnitRepository.findById(dto.getAcuId());
        if (terminalOptional.isPresent()) {
            Terminal terminal = terminalOptional.get();
            terminal.setIp(dto.getIp());
            terminal.setGateWay(dto.getGateWay());
            terminal.setDescription(dto.getDescription());
            terminal.setSubNetMask(dto.getSubNetMask());
            terminal.setTvOutput(dto.getTvOutput());
            terminal.setTvVolume(dto.getTvVolume());
            terminal.setSerialPort(dto.getSerialPort());
            terminal.setMac(dto.getMac());
            terminal.setAudioControlUnit(acu.get());
            terminal.setTerminalGroup(terminalGroupOptional.get());
            terminal.setTcuId(dto.getTcuId());
            terminal.setRegisterDate(now());
        } else {
            log.error(String.format(" update fail: terminal(id:%s) not found", id));
        }
    }

    @Override
    public void remove(long id) {
        terminalRepository.deleteById(id);
    }

    @Override
    public TerminalDTO getTerminal(long id) {
        Terminal terminal = terminalRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user(id: %s) not exist", id))
        );
        return entityToDTO(terminal);
    }

    /*terminal group */

    @Override
    public Optional<TerminalGroup> getTerminalGroup(long id) {

        return terminalGroupRepository.findById(id);
    }

    @Override
    public List<TerminalGroupDTO> getAllTerminalGroupDto() {
        List<TerminalGroup> terminalGroupList = terminalGroupRepository.findAll();
        return terminalGroupList.stream().map(TerminalGroupDTO::new).collect(Collectors.toList());
    }

    @Override
    public List<TerminalGroup> getTerminalGroupName(List<Long> id) {
        return terminalGroupRepository.findByIdIn(id);
    }


    @Override
    public long addTerminalGroupData(TerminalGroupDTO terminalGroupDTO) {
        TerminalGroup terminalGroup = new TerminalGroup().builder()
                        .name(terminalGroupDTO.getName()).description(terminalGroupDTO.getDescription()).registerDate(now()).build();
        Long newGroupId = terminalGroupRepository.save(terminalGroup).getId();
        return newGroupId;
    }

    @Override
    public void setGroup(List<Long> terminalList, Long groupId) {
        if(!terminalList.isEmpty()){
            terminalList.stream().forEach(terminalId-> terminalRepository.updateTerminalGroup(groupId,terminalId));
        }
    }

    @Override
    public boolean isExistGroup(String name) {
        return terminalGroupRepository.findByName(name).isPresent();
    }

    @Override
    public void removeGroup(long id) {
        terminalGroupRepository.deleteById(id);
    }

    @Override
    public List<TerminalDTO> getAllTerminalList(Long id) {
        List<Terminal> terminalList = terminalRepository.findByTerminalGroupId(id);
        return terminalList.stream().map(terminal -> new TerminalDTO(terminal)).collect(Collectors.toList());
    }


    @Override
    public void updateGroupInfo(UpdateTerminalDTO dto) {
        LocalDateTime now = now();
        if (dto.getDescription() != terminalGroupRepository.findById(dto.getId()).orElseThrow().getDescription()) {
            terminalGroupRepository.updateDescription(dto.getDescription(), dto.getId(),now);
        }
    }

    @Override
    public void updateGroup(Long id, List<Long> addedData, List<Long> excludedData) {
        TerminalGroup newTerminalGroup = new TerminalGroup();
        newTerminalGroup.setId(id);

        TerminalGroup noneTerminalGroup = new TerminalGroup();
        noneTerminalGroup.setId(1L);

        addedData.stream().forEach(terminalId ->
                terminalRepository.updateTerminalGroup(newTerminalGroup.getId(), terminalId)
        );

        excludedData.stream().forEach(terminalId ->
                terminalRepository.updateTerminalGroup(noneTerminalGroup.getId(), terminalId)
        );

    }

    @Override
    public void updateDeletedGroup(List<Long> Ids) {
        Ids.forEach(id -> terminalRepository.updateTerminalGroup(1L, id));
    }

    @Override
    public List<Long> getAddedData(UpdateTerminalDTO dto) {
        List<Long> exData = terminalGroupRepository.findById(dto.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("Group not found")).getTerminalList()
                .stream().map(Terminal::getId).collect(Collectors.toList());

        List<Long> added = new ArrayList<>();

        dto.getNewGroupList().forEach(newTerminal -> {
            if (!exData.contains(newTerminal)) {
                added.add(newTerminal);
            }
        });
        return added;
    }

    @Override
    public List<Long> getExcludedData(UpdateTerminalDTO dto) {
        List<Long> exData = terminalGroupRepository.findById(dto.getId())
                .orElseThrow(() -> new UserGroupNotFoundException("Group not found")).getTerminalList()
                .stream().map(Terminal::getId).collect(Collectors.toList());

        List<Long> excluded = new ArrayList<>();
        exData.forEach(exTerminal -> {
            if (!dto.getNewGroupList().contains(exTerminal)) {
                excluded.add(exTerminal);
            }
        });
        return excluded;
    }

    @Override
    public void deleteGroupById(Long id) {
        terminalGroupRepository.deleteById(id);
    }

    @Override
    public List<TerminalGroup> getAllTerminalGroupList() {
        return terminalGroupRepository.findAll();
    }

    TerminalDTO entityToDTO(Terminal terminal) {
        return new TerminalDTO(terminal);
    }

    public Page<Terminal> getTerminalSearchList(String searchKeyword, Pageable pageable){
        return terminalRepository.findByNameContaining(searchKeyword, pageable);
    }

    @Override
    public Page<TerminalGroupDTO> getTerminalGroupSearchList(String searchKeyword, Pageable pageable) {
        return terminalGroupRepository.findByNameContaining(searchKeyword, pageable);
    }
}

