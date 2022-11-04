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
        }
        if(!templateDataDTO.getPart2Lists().isEmpty()){
            templateDataDTO.getPart2Lists().remove(0);
        }
        if(!templateDataDTO.getPart3Lists().isEmpty()){
            templateDataDTO.getPart3Lists().remove(0);
        }

        Optional<Type> type = typeRepository.findById(Long.parseLong(templateDataDTO.getType()));
        Template template = new Template().builder().type(type.get())
                                            .registerDate(Instant.now()).name(templateDataDTO.getName())
                                            .description(templateDataDTO.getDescription()).build();
        Long templateId = templateRepository.save(template).getId();


        if(templateDataDTO.getType().equals("1")){
            Optional<Integer> type1Part1lastGroupId = contentGroupRepository.getLastGroupId();
            if(type1Part1lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(type1Part1lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type1ContentListId = listRepository.save(contentsList).getId();
            Optional<Template> finalTemplate = templateRepository.findById(templateId);
            finalTemplate.get().setPart1(type1ContentListId);
            templateRepository.save(finalTemplate.get());
        }


        if(templateDataDTO.getType().equals("2") || templateDataDTO.getType().equals("3")){
            //type2의 part1 영역
            Optional<Integer> tyep2part1lastGroupId = contentGroupRepository.getLastGroupId();
            if(tyep2part1lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(tyep2part1lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList type2part1contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type2part1contentListId = listRepository.save(type2part1contentsList).getId();
            Optional<Template> type2part1finalTemplate = templateRepository.findById(templateId);
            type2part1finalTemplate.get().setPart1(type2part1contentListId);
            templateRepository.save(type2part1finalTemplate.get());



            //type2의 part2 영역
            Optional<Integer> type2part2lastGroupId = contentGroupRepository.getLastGroupId();
            if(tyep2part1lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart2Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart2Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(type2part2lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart2Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart2Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList type2part2contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type2part2contentListId = listRepository.save(type2part2contentsList).getId();
            Optional<Template> type2part2finalTemplate = templateRepository.findById(templateId);
            type2part2finalTemplate.get().setPart2(type2part2contentListId);
            templateRepository.save(type2part2finalTemplate.get());
        }

        if(templateDataDTO.getType().equals("4")){
            //type3의 part1 영역
            Optional<Integer> tyep3part1lastGroupId = contentGroupRepository.getLastGroupId();
            if(tyep3part1lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(tyep3part1lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart1Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart1Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList type2part1contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type2part1contentListId = listRepository.save(type2part1contentsList).getId();
            Optional<Template> type2part1finalTemplate = templateRepository.findById(templateId);
            type2part1finalTemplate.get().setPart1(type2part1contentListId);
            templateRepository.save(type2part1finalTemplate.get());



            //type3의 part2 영역
            Optional<Integer> type3part2lastGroupId = contentGroupRepository.getLastGroupId();
            if(type3part2lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart2Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart2Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(type3part2lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart2Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart2Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList type2part2contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type2part2contentListId = listRepository.save(type2part2contentsList).getId();
            Optional<Template> type2part2finalTemplate = templateRepository.findById(templateId);
            type2part2finalTemplate.get().setPart2(type2part2contentListId);
            templateRepository.save(type2part2finalTemplate.get());

            //type3의 part2 영역
            Optional<Integer> type3part3lastGroupId = contentGroupRepository.getLastGroupId();
            if(type3part3lastGroupId.isEmpty()){
                groupId=1L;
                for(int i=0; i < templateDataDTO.getPart3Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart3Lists().get(i)));
                    ContentGroup contentGroup = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(contentGroup);
                }
            }else{
                groupId = Long.valueOf(type3part3lastGroupId.get() + 1);
                for(int i=0; i < templateDataDTO.getPart2Lists().size(); i++){
                    Optional<Content> optContent = contentsRepository.findById(Long.parseLong(templateDataDTO.getPart3Lists().get(i)));
                    ContentGroup build = new ContentGroup().builder().groupId(groupId).content(optContent.get()).registerDate(Instant.now()).build();
                    contentGroupRepository.save(build);
                }
            }
            ContentsList type3part3contentsList = new ContentsList().builder().contentGroupId(groupId).templateId(templateId).registerDate(Instant.now()).build();
            Long type3part3contentListId = listRepository.save(type3part3contentsList).getId();
            Optional<Template> type3part3finalTemplate = templateRepository.findById(templateId);
            type3part3finalTemplate.get().setPart3(type3part3contentListId);
            templateRepository.save(type3part3finalTemplate.get());
        }// todo ref


    }
}
