package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.AudioControlUnitDTO;
import com.selab.iptv.model.bean.TelevisionControlUnitDTO;
import com.selab.iptv.model.bean.TerminalDTO;
import com.selab.iptv.model.entity.AudioControlUnit;
import com.selab.iptv.model.entity.Terminal;
import com.selab.iptv.repository.AudioControlUnitRepository;
import com.selab.iptv.repository.TerminalRepository;
import com.selab.iptv.service.AudioControlUnitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.time.LocalDateTime.now;

@Slf4j
@Service
@RequiredArgsConstructor
public class AudioControlUnitImpl implements AudioControlUnitService {

    private final AudioControlUnitRepository audioControlUnitRepository;
    private final TerminalRepository terminalRepository;
    @Override
    public Page<AudioControlUnit> geAudioControlUnitList(Pageable pageable) {
        return audioControlUnitRepository.findAllBy(pageable);
    }
    @Override
    public Optional<AudioControlUnit> getAudioControlUnit(long id) {
        return audioControlUnitRepository.findById(id);
    }

    @Override
    public boolean isExist(String name) {
        return audioControlUnitRepository.findByName(name).isPresent();
    }

    @Override
    public void addAcuData(AudioControlUnitDTO dto) {
        AudioControlUnit acu = new AudioControlUnit().builder()
                .name(dto.getName()).description(dto.getDescription()).portName(dto.getPortName()).registerDate(now())
                .baudRate(dto.getBaudRate()).dataBit(dto.getDataBit()).parityBit(dto.getParityBit()).stopBit(dto.getStopBit()).build();
        audioControlUnitRepository.save(acu);
    }

    @Override
    public void updateAcuData(Long id, AudioControlUnitDTO dto) {
        Optional<AudioControlUnit> optionalACU = audioControlUnitRepository.findById(id);
        if(optionalACU.isPresent()){
            AudioControlUnit acu = optionalACU.get();
            acu.setDescription(dto.getDescription());
            acu.setPortName(dto.getPortName());
            acu.setBaudRate(dto.getBaudRate());
            acu.setDataBit(dto.getDataBit());
            acu.setParityBit(dto.getParityBit());
            acu.setStopBit(dto.getStopBit());
            acu.setRegisterDate(now());
            audioControlUnitRepository.save(acu);
        }
    }

    @Override
    public void removeAcuData(Long id) {
        audioControlUnitRepository.deleteById(id);
    }

    @Override
    public List<AudioControlUnit> getAllAudioControlUnitList() {
        return audioControlUnitRepository.findAll();
    }

    @Override
    public List<TerminalDTO> getAllTerminalList(Long id) {
        List<Terminal> terminalList = terminalRepository.findByAudioControlUnitId(id);
        return terminalList.stream().map(terminal -> new TerminalDTO(terminal)).collect(Collectors.toList());
    }

    @Override
    public void updateDeletedTerminalAcuId(List<Long> ids) {
        ids.forEach(id -> terminalRepository.updateTerminalAcuId(1L,id));
    }

    @Override
    public Page<AudioControlUnit> getAudioControlSearchList(String searchKeyword, Pageable pageable) {
        return audioControlUnitRepository.findByNameContaining(searchKeyword, pageable);
    }
}
