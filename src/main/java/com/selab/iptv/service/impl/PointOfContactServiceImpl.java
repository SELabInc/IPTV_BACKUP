package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.PointOfContactDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.PointOfContactService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PointOfContactServiceImpl implements PointOfContactService {

    private final PointOfContactRepository pointOfContactRepository;
    private final TerminalGroupForPointOfContactRepository terminalGroupForPointOfContactRepository;
    private final TerminalGroupRepository terminalGroupRepository;
    private final TtsRepository ttsRepository;
    private final TemplateRepository templateRepository;
    private final ContentRepository contentRepository;
    private static final ModelMapper modelMapper = new ModelMapper();

    static {
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
    }

    public static PointOfContactDTO entityToDto(PointOfContact pointOfContact) {
        return modelMapper.map(pointOfContact, PointOfContactDTO.class);
    }

    @Override
    public Page<PointOfContactDTO> getAllBroadCasting(Pageable pageable) {
        return pointOfContactRepository.findAll(pageable).map(PointOfContactServiceImpl::entityToDto);
    }

    @Override
    public Page<PointOfContactDTO> getFindAll(Pageable pageable) {
        Page<PointOfContactDTO> allBroadCasting = getAllBroadCasting(pageable);
        List<Long> pointContactGroupIds = allBroadCasting.getContent().stream()
                .map(pointOfContactDTO -> pointOfContactDTO.getTerminalGroupForPointOfContact().getTerminalGroupId())
                .collect(Collectors.toList());
        List<TerminalGroup> terminalGroups = terminalGroupRepository.findByIdIn(pointContactGroupIds);
        Map<Long, TerminalGroup> mappingName = terminalGroups.stream().collect(Collectors.toMap(TerminalGroup::getId, terminalGroup -> terminalGroup));

        List<PointOfContactDTO> dtos = allBroadCasting.getContent().stream()
                .map(pointOfContactDTO -> {
                    Long terminalGroupId = pointOfContactDTO.getTerminalGroupForPointOfContact().getTerminalGroupId();
                    TerminalGroup terminalGroup = mappingName.getOrDefault(terminalGroupId, null);
                    if (terminalGroup != null) {
                        pointOfContactDTO.setTerminalGroupName(Collections.singletonList(terminalGroup.getName()));
                    }
                    if (pointOfContactDTO.getTemplateId() != null) {
                        Optional<Template> templateId = templateRepository.findById(pointOfContactDTO.getTemplateId());
                        pointOfContactDTO.setTemplateName(templateId.isPresent() ? templateId.get().getName() : "");
                    } else if (pointOfContactDTO.getTtsId() != null) {
                        Optional<Tts> ttsId = ttsRepository.findById(pointOfContactDTO.getTtsId());
                        pointOfContactDTO.setTtsName(ttsId.isPresent() ? ttsId.get().getName() : "");
                    } else if (pointOfContactDTO.getMp3Id() != null) {
                        Optional<Content> mp3Id = contentRepository.findById(pointOfContactDTO.getMp3Id());
                        pointOfContactDTO.setMp3Name(mp3Id.isPresent() ? mp3Id.get().getFileName() : "");
                    } else if (pointOfContactDTO.getStreamingId() != null) {
                        Optional<Content> streamingId = contentRepository.findById(pointOfContactDTO.getStreamingId());
                        pointOfContactDTO.setStreamingName(streamingId.isPresent() ? streamingId.get().getFileName() : "");
                    }
                    return pointOfContactDTO;
                })
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, pageable, allBroadCasting.getTotalElements());
    }

    @Override
    public Page<PointOfContactDTO> getSearchBroadCasting(String searchKeyword, Pageable pageable) {
        Page<PointOfContact> broadcastingList = pointOfContactRepository.findByPointOfContactNameContaining(searchKeyword, pageable);

        List<Long> pointContactGroupIds = broadcastingList.getContent().stream()
                .map(pointOfContact -> pointOfContact.getTerminalGroupForPointOfContact().getTerminalGroupId())
                .collect(Collectors.toList());

        List<TerminalGroup> terminalGroups = terminalGroupRepository.findByIdIn(pointContactGroupIds);
        Map<Long, TerminalGroup> mappingName = terminalGroups.stream().collect(Collectors.toMap(TerminalGroup::getId, terminalGroup -> terminalGroup));

        List<PointOfContactDTO> dtos = broadcastingList.getContent().stream()
                .map(pointOfContact -> {
                    Long terminalGroupId = pointOfContact.getTerminalGroupForPointOfContact().getTerminalGroupId();
                    TerminalGroup terminalGroup = mappingName.getOrDefault(terminalGroupId, null);
                    PointOfContactDTO pointOfContactDTO = PointOfContactServiceImpl.entityToDto(pointOfContact);
                    if (terminalGroup != null) {
                        pointOfContactDTO.setTerminalGroupName(Collections.singletonList(terminalGroup.getName()));
                    }
                    if (pointOfContactDTO.getTemplateId() != null) {
                        Optional<Template> templateId = templateRepository.findById(pointOfContactDTO.getTemplateId());
                        pointOfContactDTO.setTemplateName(templateId.isPresent() ? templateId.get().getName() : "");
                    } else if (pointOfContactDTO.getTtsId() != null) {
                        Optional<Tts> ttsId = ttsRepository.findById(pointOfContactDTO.getTtsId());
                        pointOfContactDTO.setTtsName(ttsId.isPresent() ? ttsId.get().getName() : "");
                    } else if (pointOfContactDTO.getMp3Id() != null) {
                        Optional<Content> mp3Id = contentRepository.findById(pointOfContactDTO.getMp3Id());
                        pointOfContactDTO.setMp3Name(mp3Id.isPresent() ? mp3Id.get().getFileName() : "");
                    } else if (pointOfContactDTO.getStreamingId() != null) {
                        Optional<Content> streamingId = contentRepository.findById(pointOfContactDTO.getStreamingId());
                        pointOfContactDTO.setStreamingName(streamingId.isPresent() ? streamingId.get().getFileName() : "");
                    }
                    return pointOfContactDTO;
                })
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, broadcastingList.getTotalElements());
    }


    @Override
    public void add(@RequestBody PointOfContactDTO dto) {
        for (int i = 0; i < dto.getTerminalGroupList().size(); i++) {
            PointOfContact broadcastingList = modelMapper.map(dto, PointOfContact.class);
            TerminalGroupForPointOfContact terminalGroupForPointOfContact = TerminalGroupForPointOfContact.builder()
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForPointOfContactRepository.save(terminalGroupForPointOfContact);

            broadcastingList.setTerminalGroupForPointOfContact(terminalGroupForPointOfContact);
            broadcastingList.setRegisterDate(LocalDateTime.now());
            pointOfContactRepository.save(broadcastingList);
        }
    }

    @Override
    public boolean isExist(String name) {
        List<PointOfContact> pointOfContactCount = pointOfContactRepository.findByPointOfContactName(name);
        List<TerminalGroup> allTerminalGroups = terminalGroupRepository.findAll();
        if (pointOfContactCount.size() > allTerminalGroups.size()) {
            return false;
        }
        return pointOfContactRepository.existsByPointOfContactName(name);
    }

    @Override
    public boolean isExistSerialPort(String serialPort) {
        List<PointOfContact> pointOfContactCount = pointOfContactRepository.findBySerialPort(serialPort);
        List<TerminalGroup> allTerminalGroups = terminalGroupRepository.findAll();
        if (pointOfContactCount.size() > allTerminalGroups.size()) {
            return false;
        }
        return pointOfContactRepository.existsBySerialPort(serialPort);
    }

    @Override
    public PointOfContactDTO getId(Long id) {
        Optional<PointOfContact> selectList = pointOfContactRepository.findById(id);
        PointOfContactDTO resultDTO = null;
        if (selectList.isPresent()) {
            PointOfContact pointOfContact = selectList.get();
            PointOfContactDTO pointOfContactDTO = modelMapper.map(pointOfContact, PointOfContactDTO.class);
            Long terminalGroupId = pointOfContactDTO.getTerminalGroupForPointOfContact().getTerminalGroupId();
            terminalGroupRepository.findById(terminalGroupId).ifPresent(terminalGroup -> pointOfContactDTO.setTerminalGroupName(Collections.singletonList(terminalGroup.getName())));
            if (pointOfContactDTO.getTemplateId() != null) {
                Optional<Template> templateId = templateRepository.findById(pointOfContactDTO.getTemplateId());
                pointOfContactDTO.setTemplateName(templateId.isPresent() ? templateId.get().getName() : "");
            } else if (pointOfContactDTO.getTtsId() != null) {
                Optional<Tts> ttsId = ttsRepository.findById(pointOfContactDTO.getTtsId());
                pointOfContactDTO.setTtsName(ttsId.isPresent() ? ttsId.get().getName() : "");
            } else if (pointOfContactDTO.getMp3Id() != null) {
                Optional<Content> mp3Id = contentRepository.findById(pointOfContactDTO.getMp3Id());
                pointOfContactDTO.setMp3Name(mp3Id.isPresent() ? mp3Id.get().getFileName() : "");
            } else if (pointOfContactDTO.getStreamingId() != null) {
                Optional<Content> streamingId = contentRepository.findById(pointOfContactDTO.getStreamingId());
                pointOfContactDTO.setStreamingName(streamingId.isPresent() ? streamingId.get().getFileName() : "");
            }
            resultDTO = pointOfContactDTO;
        }
        return resultDTO;
    }

    @Override
    public List<PointOfContact> getPointOfContactName(String pointOfContactName) {
        return pointOfContactRepository.findByPointOfContactName(pointOfContactName);
    }

    @Override
    public void delete(String pointOfContactName) {
        List<PointOfContact> nameList = pointOfContactRepository.findByPointOfContactName(pointOfContactName);
        pointOfContactRepository.deleteAllInBatch(nameList);
        for (PointOfContact pointOfContact : nameList) {
            List<TerminalGroupForPointOfContact> terminalGroupForPointOfContacts = Collections.singletonList(pointOfContact.getTerminalGroupForPointOfContact());
            terminalGroupForPointOfContactRepository.deleteAll(terminalGroupForPointOfContacts);
        }
    }

    @Override
    public void update(Long id, PointOfContactDTO dto) {
        TerminalGroupForPointOfContact terminalGroupForPointOfContact = TerminalGroupForPointOfContact.builder()
                                                                        .id(dto.getTerminalGroupForPointOfContactId())
                                                                        .terminalGroupId(dto.getTerminalGroupId())
                                                                        .registerDate(dto.getRegisterDate()).build();
        PointOfContact broadcastingList = modelMapper.map(dto, PointOfContact.class);
        Optional.ofNullable(dto.getMp3Id()).ifPresent(broadcastingList::setMp3Id);
        Optional.ofNullable(dto.getStreamingId()).ifPresent(broadcastingList::setStreamingId);
        Optional.ofNullable(dto.getTtsId()).ifPresent(broadcastingList::setTtsId);
        Optional.ofNullable(dto.getTemplateId()).ifPresent(broadcastingList::setTemplateId);
        broadcastingList.setTerminalGroupForPointOfContact(terminalGroupForPointOfContact);
        broadcastingList.setRegisterDate(LocalDateTime.now());
        pointOfContactRepository.save(broadcastingList);
    }
}
