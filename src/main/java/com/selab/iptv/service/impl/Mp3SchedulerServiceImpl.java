package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.Mp3ScheduleDTO;
import com.selab.iptv.model.entity.MP3Schedule;
import com.selab.iptv.model.entity.Mp3TerminalGroupList;
import com.selab.iptv.model.entity.TerminalGroupForMp3Schedule;
import com.selab.iptv.repository.MP3ScheduleRepository;
import com.selab.iptv.repository.Mp3TerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForMp3ScheduleRepository;
import com.selab.iptv.service.Mp3ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.net.ConnectException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class Mp3SchedulerServiceImpl implements Mp3ScheduleService {
    private WebClient apiClient;
    @Value("${addResult.api}")
    private String schedulerAddResultApi;
    private final MP3ScheduleRepository mp3ScheduleRepository;
    private final Mp3TerminalGroupListRepository mp3TerminalGroupListRepository;
    private final TerminalGroupForMp3ScheduleRepository terminalGroupForMp3ScheduleRepository;

    public Mp3ScheduleDTO entityToDto(MP3Schedule mp3){
        return Mp3ScheduleDTO.builder().id(mp3.getId()).mp3Id(mp3.getMp3Id()).terminalGroupId(mp3.getTerminalGroupId()).terminalGroup(mp3.getTerminalGroup())
                .startDateEntityData(mp3.getStartDate()).endDateEntityData(mp3.getEndDate()).isSucceed(mp3.getIsSucceed()).daysOfWeek(mp3.getDaysOfWeek())
                .color(mp3.getColor()).description(mp3.getDescription()).name(mp3.getName()).registerDate(mp3.getRegisterDate()).build();
    }


    @Override
    public void addSchedule(Mp3ScheduleDTO dto) {
        Long terminalGroupForMp3Schedule_groupId;

        MP3Schedule schedule = MP3Schedule.builder().name(dto.getName()).description(dto.getDescription()).color(dto.getColor()).daysOfWeek(dto.getDaysOfWeek())
                .endDate(LocalDateTime.parse(dto.getEndDate())).startDate(LocalDateTime.parse(dto.getStartDate())).terminalGroupId(dto.getTerminalGroupId()).terminalGroup(Long.valueOf(dto.getTerminalGroupIdList().get(0)))
                .isSucceed("F").mp3Id(Long.valueOf(dto.getMp3IdList().get(0))).registerDate(LocalDateTime.now()).build();

        Long mp3ScheduleId = mp3ScheduleRepository.save(schedule).getId();

        Optional<Integer> lastGroupIdTerminalGroupForMp3Schedule = terminalGroupForMp3ScheduleRepository.getLastGroupId();
        if(lastGroupIdTerminalGroupForMp3Schedule.isEmpty()){
            terminalGroupForMp3Schedule_groupId =1L;
            insertTerminalGroupIdForMp3Schedule(dto, terminalGroupForMp3Schedule_groupId);

        }else{
            terminalGroupForMp3Schedule_groupId = Long.valueOf(lastGroupIdTerminalGroupForMp3Schedule.get() + 1);
            insertTerminalGroupIdForMp3Schedule(dto, terminalGroupForMp3Schedule_groupId);
        }
        Mp3TerminalGroupList mp3TerminalGroupList = new Mp3TerminalGroupList().builder()
                .terminalGroupForMp3ScheduleGroupId(terminalGroupForMp3Schedule_groupId)
                .mP3ScheduleId(mp3ScheduleId).registerDate(LocalDateTime.now()).build();
        Long mp3TerminalGroupListId = mp3TerminalGroupListRepository.save(mp3TerminalGroupList).getId();

        Optional<MP3Schedule> finalSchedule = mp3ScheduleRepository.findById(mp3ScheduleId);
        finalSchedule.get().setTerminalGroupId(mp3TerminalGroupListId);
        mp3ScheduleRepository.save(finalSchedule.get());

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//                .baseUrl(schedulerAddResultApi)
//                .clientConnector(new ReactorClientHttpConnector(client))
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/mp3/add?id="+mp3ScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" MP3 schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("MP3 Schedule api response = ", responseString);

    }

    private void insertTerminalGroupIdForMp3Schedule(Mp3ScheduleDTO dto, Long terminalGroupForMp3Schedule_groupId) {
        for(int i = 0; i < dto.getTerminalGroupIdList().size(); i++){
            TerminalGroupForMp3Schedule mp3Schedule = new TerminalGroupForMp3Schedule().builder()
                    .groupId(terminalGroupForMp3Schedule_groupId)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForMp3ScheduleRepository.save(mp3Schedule);
        }
    }

    @Override
    public Page<Mp3ScheduleDTO> getAllScheduleList(Pageable pageable) {
        return mp3ScheduleRepository.findAll(pageable).map(mp3Schedule -> entityToDto(mp3Schedule));
    }

    @Override
    public boolean isExist(String name) {
        return mp3ScheduleRepository.findByName(name).isPresent();
    }

    @Override
    public Mp3ScheduleDTO getFindName(String name) {
        MP3Schedule mp3Schedule =  mp3ScheduleRepository.findAllByName(name);

        return entityToDto(mp3Schedule);
    }

    @Override
    public List<MP3Schedule> getFindAll() {
        return mp3ScheduleRepository.findAll();
    }

    @Override
    public List<MP3Schedule> getFindById(Long mp3Id) {
        return mp3ScheduleRepository.findAllById(mp3Id);
    }

    @Override
    public void deleteByMp3Schedule(Long mp3Id) {
        mp3ScheduleRepository.deleteById(mp3Id);
    }

    @Override
    public void updateMp3Schedule(Mp3ScheduleDTO dto) {
        MP3Schedule mp3Schedule = MP3Schedule.builder()
                .id(dto.getId())
                .mp3Id(dto.getMp3Id())
                .name(dto.getName())
                .color(dto.getColor())
                .isSucceed(dto.getIsSucceed())
                .description(dto.getDescription())
                .daysOfWeek(dto.getDaysOfWeek())
                .terminalGroupId(dto.getTerminalGroupId())
                .terminalGroup(dto.getTerminalGroup())
                .startDate(LocalDateTime.parse(dto.getStartDate()))
                .endDate(LocalDateTime.parse(dto.getEndDate()))
                .registerDate(LocalDateTime.now(ZoneId.of("Asia/Seoul")))
                .build();

        mp3ScheduleRepository.save(mp3Schedule);
    }

    @Override
    public List<MP3Schedule> getTerminalGroupList(Long terminalGroup) {
        return mp3ScheduleRepository.findByTerminalGroup(terminalGroup);
    }
}
