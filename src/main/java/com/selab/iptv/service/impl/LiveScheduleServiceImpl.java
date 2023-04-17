package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.LiveScheduleDTO;
import com.selab.iptv.model.entity.LiveSchedule;
import com.selab.iptv.model.entity.LiveTerminalGroupList;
import com.selab.iptv.model.entity.TerminalGroupForLiveSchedule;
import com.selab.iptv.repository.LiveScheduleRepository;
import com.selab.iptv.repository.LiveTerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForLiveScheduleRepository;
import com.selab.iptv.service.LiveScheduleService;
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
import java.time.*;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class LiveScheduleServiceImpl implements LiveScheduleService {

    @Value("${addResult.api}")
    private String schedulerAddResultApi;

    private final LiveScheduleRepository liveScheduleRepository;
    private final LiveTerminalGroupListRepository liveTerminalGroupListRepository;
    private final TerminalGroupForLiveScheduleRepository TgForLiveScheduleRepo;

    private WebClient apiClient;

    public LiveScheduleDTO entityToDto(LiveSchedule schedule){
        return LiveScheduleDTO.builder()
                .id(schedule.getId()).streamingId(schedule.getStreamingId()).terminalGroupId(schedule.getTerminalGroupId()).daysOfWeek(schedule.getDaysOfWeek())
                .startDateEntityData(schedule.getStartDate()).color(schedule.getColor()).isSucceed(schedule.getIsSucceed()).endDateEntityData(schedule.getEndDate())
                .registerDate(schedule.getRegisterDate()).terminalGroup(schedule.getTerminalGroup())
                .name(schedule.getName()).description(schedule.getDescription())
                .build();
    }
    @Override
    public Page<LiveScheduleDTO> getAllScheduleList(Pageable pageable) {
        return liveScheduleRepository.findAll(pageable).map(streaming -> entityToDto(streaming));
    }

    @Override
    public boolean isExist(String name) {
        return liveScheduleRepository.findByName(name).isPresent();
    }

    public Instant stringToInstantDate(String date){
        LocalDateTime loc = LocalDateTime.parse(date);
        return loc.toInstant(ZoneOffset.UTC);
    }
//string -> instant -> localdatetime
    public LocalDateTime instantToLoc(Instant date){
        return LocalDateTime.ofInstant(date, ZoneOffset.UTC);
    }

    public LocalDateTime dateConvert(String date){
        LocalDateTime loc = LocalDateTime.parse(date);
        Instant instant = loc.toInstant(ZoneOffset.UTC);
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }

    @Override
    public void addSchedule(LiveScheduleDTO dto) {
        Long terminalGroupForLiveSchedule_groupId;

        LiveSchedule liveSchedule = LiveSchedule.builder().description(dto.getDescription()).name(dto.getName()).streamingId(Long.valueOf(dto.getStreamingIdList().get(0))).terminalGroupId(dto.getTerminalGroupId())
                .terminalGroup(Long.valueOf(dto.getTerminalGroupIdList().get(0))).isSucceed("F").startDate(dateConvert(dto.getStartDate())).endDate(dateConvert(dto.getEndDate())).registerDate(LocalDateTime.now())
                .color(dto.getColor()).daysOfWeek(dto.getDaysOfWeek()).build();
        Long liveScheduleId = liveScheduleRepository.save(liveSchedule).getId();

        Optional<Integer> lastGroupId = TgForLiveScheduleRepo.getLastGroupId();

        if(lastGroupId.isEmpty()){
            terminalGroupForLiveSchedule_groupId = 1L;
            insertTerminalGroupIdForLiveSchedule(terminalGroupForLiveSchedule_groupId, dto);
        }else{
            terminalGroupForLiveSchedule_groupId = Long.valueOf(lastGroupId.get() + 1);
            insertTerminalGroupIdForLiveSchedule(terminalGroupForLiveSchedule_groupId, dto);
        }

        LiveTerminalGroupList liveTerminalGroupList = new LiveTerminalGroupList().builder()
                .terminalGroupForLiveScheduleGroupId(terminalGroupForLiveSchedule_groupId)
                .liveScheduleId(liveScheduleId).registerDate(LocalDateTime.now()).build();
        Long liveTerminalGroupListID = liveTerminalGroupListRepository.save(liveTerminalGroupList).getId();

        Optional<LiveSchedule> finalLiveSchedule = liveScheduleRepository.findById(liveScheduleId);
        finalLiveSchedule.get().setTerminalGroupId(liveTerminalGroupListID);
        liveScheduleRepository.save(finalLiveSchedule.get());

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (아직 응답값 추가되지않음)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//        apiClient = WebClient.builder()
//                .baseUrl(schedulerAddResultApi)
//                .clientConnector(new ReactorClientHttpConnector(client))
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/liveSchedule/add?id="+liveScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" LIVE schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("LIVE Schedule api response = ", responseString);
    }

    private void insertTerminalGroupIdForLiveSchedule(Long groupIdForLiveSchedule, LiveScheduleDTO dto) {
        for(int i = 0; i < dto.getTerminalGroupIdList().size(); i++){
            TerminalGroupForLiveSchedule forLiveSchedule = new TerminalGroupForLiveSchedule().builder()
                    .groupId(groupIdForLiveSchedule)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            TgForLiveScheduleRepo.save(forLiveSchedule);
        }
    }

    @Override
    public LiveScheduleDTO getFindName(String name) {
        LiveSchedule liveSchedule = liveScheduleRepository.findAllByName(name);

        return entityToDto(liveSchedule);
    }

    @Override
    public List<LiveSchedule> getFindAll() {
        return liveScheduleRepository.findAll();
    }

    @Override
    public List<LiveSchedule> getFindById(Long liveId) {
        return liveScheduleRepository.findAllById(liveId);
    }

    @Override
    public void deleteByLiveSchedule(Long liveId) {
        liveScheduleRepository.deleteById(liveId);
    }

    @Override
    public void updateLiveSchedule(LiveScheduleDTO dto) {
        LiveSchedule liveSchedule = LiveSchedule.builder()
                .id(dto.getId())
                .streamingId(dto.getStreamingId())
                .name(dto.getName())
                .color(dto.getColor())
                .isSucceed(dto.getIsSucceed())
                .daysOfWeek(dto.getDaysOfWeek())
                .description(dto.getDescription())
                .terminalGroup(dto.getTerminalGroup())
                .terminalGroupId(dto.getTerminalGroupId())
                .startDate(LocalDateTime.parse(dto.getStartDate()))
                .endDate(LocalDateTime.parse(dto.getEndDate()))
                .registerDate(LocalDateTime.now(ZoneId.of("Asia/Seoul")))
                .build();

        liveScheduleRepository.save(liveSchedule);
    }

    @Override
    public List<LiveSchedule> getTerminalGroupList(Long terminalGroup) {
        return liveScheduleRepository.findByTerminalGroup(terminalGroup);
    }
}
