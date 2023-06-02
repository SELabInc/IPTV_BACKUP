package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.ContentDTO;
import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.TemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {

    private final ContentGroupRepository contentGroupRepository;
    private final TemplateRepository templateRepository;
    private final TypeRepository typeRepository;
    private final ContentRepository contentRepository;
    private final ContentListRepository listRepository;
    @Override
    public boolean isExist(String name) {
        return templateRepository.findByName(name).isPresent();
    }

    @Override
    public Page<TemplateDataDTO> getTemplateDTOList(Pageable pageable) {
        return templateRepository.findAll(pageable).map(template -> entityToDTO(template));
    }

    @Override
    public List<TemplateDataDTO> getTemplateDTOList() {
        return templateRepository.findAll().stream().map(template -> entityToDTO(template)).collect(Collectors.toList());
    }

    @Override
    public Page<ContentDTO> getTypeSearchData(String optionType, Pageable paging) {
        return contentRepository.findByType(optionType, paging).map(contentData -> new ContentDTO(contentData));
    }

    TemplateDataDTO entityToDTO(Template template) {
        return TemplateDataDTO.builder().name(template.getName()).description(template.getDescription())
                                        .type(template.getType().getId().toString()).id(template.getId()).registerDate(template.getRegisterDate()).build();
    }

    @Override
    public void addTemplateData(TemplateDataDTO templateDataDTO) {
        Long templatePartId = null;
        Integer lastGroupId = contentGroupRepository.getLastTemplatePartId().orElse(0);

        Optional<Type> type = typeRepository.findById(Long.valueOf(templateDataDTO.getType()));
        Template template = new Template().builder()
                .type(type.get())
                .registerDate(Instant.now())
                .name(templateDataDTO.getName())
                .description(templateDataDTO.getDescription())
                .build();

        Long templateId = templateRepository.save(template).getId();

        for (List<String> partList : Arrays.asList(templateDataDTO.getPart1Lists(), templateDataDTO.getPart2Lists(), templateDataDTO.getPart3Lists())) {
            if (!partList.isEmpty()) {
                partList.remove(0);

                if (templatePartId == null) {
                    templatePartId = 1L;
                } else {
                    templatePartId = Long.valueOf(lastGroupId + 1);
                    lastGroupId++;
                }

                ContentsList contentsList = new ContentsList().builder()
                        .contentGroupId(templatePartId)
                        .templateId(templateId)
                        .registerDate(Instant.now())
                        .build();

                Long contentListId = listRepository.save(contentsList).getId();

                for (String contentId : partList) {
                    Optional<Content> optContent = contentRepository.findById(Long.parseLong(contentId));
                    ContentGroup contentGroup = new ContentGroup().builder()
                            .templatePartId(contentListId)
                            .content(optContent.get())
                            .registerDate(Instant.now())
                            .build();
                    contentGroupRepository.save(contentGroup);
                }

                if (partList == templateDataDTO.getPart1Lists()) {
                    Optional<Template> finalTemplate = templateRepository.findById(templateId);
                    finalTemplate.get().setPart1(contentListId);
                    templateRepository.save(finalTemplate.get());
                } else if (partList == templateDataDTO.getPart2Lists()) {
                    Optional<Template> finalTemplate = templateRepository.findById(templateId);
                    finalTemplate.get().setPart2(contentListId);
                    templateRepository.save(finalTemplate.get());
                } else if (partList == templateDataDTO.getPart3Lists()) {
                    Optional<Template> finalTemplate = templateRepository.findById(templateId);
                    finalTemplate.get().setPart3(contentListId);
                    templateRepository.save(finalTemplate.get());
                }
            }
        }
    }


}
