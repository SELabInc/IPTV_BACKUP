package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TemplateDataDTO;
import com.selab.iptv.model.bean.TemplateProcessData;
import com.selab.iptv.model.entity.*;
import com.selab.iptv.repository.*;
import com.selab.iptv.service.TemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {

    private final ContentGroupRepository contentGroupRepository;
    private final TemplateRepository templateRepository;
    private final TypeRepository typeRepository;
    private final ContentsRepository contentsRepository;
    private final ContentListRepository listRepository;

    @Override
    public TemplateProcessData addTemplateDataType1(TemplateDataDTO templateDataDTO) {
        Long groupId;
        Optional<Type> type = typeRepository.findById(Long.parseLong(templateDataDTO.getType()));
        Template template = new Template().builder().type(type.get()).registerDate(Instant.now()).build();
        Long templateId = templateRepository.save(template).getId();
        templateDataDTO.getContentLists().remove(0);


        Optional<Integer> lastGroupId = contentGroupRepository.getLastGroupId();
        if(lastGroupId.isEmpty()){
            groupId=1L;
            for(int i=0; i < templateDataDTO.getContentLists().size(); i++){
                Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getContentLists().get(i)));
                ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                contentGroupRepository.save(contentGroup);
            }
        }else{
             groupId = Long.valueOf(lastGroupId.get() + 1);
            for (String s : templateDataDTO.getContentLists()) {
                Optional<Content> optContent = contentsRepository.findById(Long.parseLong(s));
                ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                contentGroupRepository.save(build);
            }
        }
        ContentsList contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
        Long contentListId = listRepository.save(contentsList).getId();
        Optional<Template> finalTemplate = templateRepository.findById(templateId);
        finalTemplate.get().setPart1(contentListId);
        templateRepository.save(finalTemplate.get());
        TemplateProcessData data = new TemplateProcessData(templateId,groupId,templateDataDTO.getType());
        return data;
    }

    @Override
    public boolean isExist(String name) {
        return templateRepository.findByName(name).isPresent();
    }

    @Override
    public void addTemplateData(TemplateDataDTO templateDataDTO) {
        Long groupId;
        if(!templateDataDTO.getPart1Lists().isEmpty()){
            templateDataDTO.getPart1Lists().remove(0);
        } else if(!templateDataDTO.getPart2Lists().isEmpty()){
            templateDataDTO.getPart2Lists().remove(0);
        }else if(templateDataDTO.getPart3Lists().isEmpty()){
            templateDataDTO.getPart3Lists().remove(0);
        }

        Optional<Type> type = typeRepository.findById(Long.parseLong(templateDataDTO.getType()));
        Template template = new Template().builder().type(type.get())
                                            .registerDate(Instant.now()).name(templateDataDTO.getName())
                                            .description(templateDataDTO.getDescription()).build();
        Long templateId = templateRepository.save(template).getId();

        Optional<Integer> lastGroupId = contentGroupRepository.getLastGroupId();
        if(templateDataDTO.getType().equals("1")){
            if(lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long contentListId = listRepository.save(contentsList).getId();
            Optional<Template> finalTemplate = templateRepository.findById(templateId);
            finalTemplate.get().setPart1(contentListId);
            templateRepository.save(finalTemplate.get());
        }
    }
}
