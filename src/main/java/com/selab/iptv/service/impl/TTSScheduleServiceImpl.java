package com.selab.iptv.service.impl;

import com.selab.iptv.model.bean.TTSScheduleDTO;
import com.selab.iptv.model.entity.TTSSchedule;
import com.selab.iptv.model.entity.TTSTerminalGroupList;
import com.selab.iptv.model.entity.TerminalGroupForTTSSchedule;
import com.selab.iptv.repository.TTSScheduleRepository;
import com.selab.iptv.repository.TTSTerminalGroupListRepository;
import com.selab.iptv.repository.TerminalGroupForTTSScheduleRepository;
import com.selab.iptv.service.TTSScheduleService;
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
public class TTSScheduleServiceImpl implements TTSScheduleService {
    private WebClient apiClient;

    @Value("${addResult.api}")
    private String schedulerAddResultApi;
    private final TTSScheduleRepository ttsScheduleRepository;
    private final TTSTerminalGroupListRepository ttsTerminalGroupListRepo;
    private final TerminalGroupForTTSScheduleRepository terminalGroupForTtsScheduleRepo;

    public TTSScheduleDTO entityToDto(TTSSchedule ttsSchedule){
        return TTSScheduleDTO.builder().id(ttsSchedule.getId()).ttsId(ttsSchedule.getTtsId()).terminalGroupId(ttsSchedule.getTerminalGroupId()).daysOfWeek(ttsSchedule.getDaysOfWeek())
                .startDateEntityData(ttsSchedule.getStartDate()).endDateEntityData(ttsSchedule.getEndDate()).description(ttsSchedule.getDescription()).terminalGroup(ttsSchedule.getTerminalGroup())
                .name(ttsSchedule.getName()).isSucceed(ttsSchedule.getIsSucceed()).registerDate(ttsSchedule.getRegisterDate()).color(ttsSchedule.getColor()).build();
    }
    @Override
    public List<TTSSchedule> getFindAll() { return ttsScheduleRepository.findAll();}

    @Override
    public void addTTSSchedule(TTSScheduleDTO dto) {
        Long terminalGroupForTtsSchedule_groupId;

        TTSSchedule ttsSchedule = new TTSSchedule().builder().ttsId(Long.valueOf(dto.getTtsList().get(0))).daysOfWeek(dto.getDaysOfWeek())
                .startDate(LocalDateTime.parse(dto.getStartDate())).endDate(LocalDateTime.parse(dto.getEndDate())).description(dto.getDescription())
                .terminalGroup(Long.valueOf(dto.getTerminalGroupIdList().get(0))).name(dto.getName()).isSucceed("F").registerDate(LocalDateTime.now()).color(dto.getColor()).build();
        Long ttsScheduleId = ttsScheduleRepository.save(ttsSchedule).getId();

        Optional<Integer> lastGroupIdTerminalGroupForTTSSchedule = terminalGroupForTtsScheduleRepo.getLastGroupId();

        if(lastGroupIdTerminalGroupForTTSSchedule.isEmpty()){
            terminalGroupForTtsSchedule_groupId =1L;
            insertTerminalGroupIdLIstForTtsSchedule(terminalGroupForTtsSchedule_groupId, dto);
        }else{
            terminalGroupForTtsSchedule_groupId = Long.valueOf(lastGroupIdTerminalGroupForTTSSchedule.get()+1);
            insertTerminalGroupIdLIstForTtsSchedule(terminalGroupForTtsSchedule_groupId, dto);
        }

        TTSTerminalGroupList terminalGroupList = new TTSTerminalGroupList().builder()
                .terminalGroupForScheduleGroupId(terminalGroupForTtsSchedule_groupId)
                .ttsScheduleId(ttsScheduleId).registerDate(LocalDateTime.now()).build();
        Long ttsTerminalGroupListId = ttsTerminalGroupListRepo.save(terminalGroupList).getId();

        Optional<TTSSchedule> finalTtsSchedule = ttsScheduleRepository.findById(ttsScheduleId);
        finalTtsSchedule.get().setTerminalGroupId(ttsTerminalGroupListId);
        ttsScheduleRepository.save(finalTtsSchedule.get());

        //todo  api 연동 isSucceed 컬럼 api 응답 정상일때 Y로 변경 (응답값을 알아야함)
//        HttpClient client = HttpClient.create()
//                .responseTimeout(Duration.ofSeconds(1));
//
//        apiClient = WebClient.builder()
//        .baseUrl(schedulerAddResultApi)
//        .clientConnector(new ReactorClientHttpConnector(client))
//        .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//        .build();
//        Mono<String> mono = apiClient.get()
//                .uri("/schedule/tts/add?id="+ttsScheduleId)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .retrieve()
//                .bodyToMono(String.class)
//                .doOnError(error -> log.error(" TTS schedule api call error : {}, {}",error.getMessage(), error.getClass()))
//                .onErrorReturn(ConnectException.class, "connectionError")
//                .onErrorReturn(WebClientRequestException.class, "WebClientRequestException");
//        String responseString = mono.block();
//        log.info("TTS Schedule api response {} ", responseString);
    }

    private void insertTerminalGroupIdLIstForTtsSchedule(Long groupIdForTtsSchedule,TTSScheduleDTO dto) {
        for(int i = 0; i < dto.getTerminalGroupIdList().size(); i++){
            TerminalGroupForTTSSchedule forTtsSchedule = new TerminalGroupForTTSSchedule().builder()
                    .groupId(groupIdForTtsSchedule)
                    .terminalGroupId(Long.valueOf(dto.getTerminalGroupIdList().get(i)))
                    .registerDate(LocalDateTime.now()).build();
            terminalGroupForTtsScheduleRepo.save(forTtsSchedule);
        }
    }

    @Override
    public Page<TTSScheduleDTO> getAllTTSScheduleList(Pageable pageable) {
        return ttsScheduleRepository.findAll(pageable).map(ttsSchedule -> entityToDto(ttsSchedule));
    }

    @Override
    public boolean isExist(String name) {
        return ttsScheduleRepository.findByName(name).isPresent();
    }


    @Override
    public TTSScheduleDTO getFindName(String name) {
        TTSSchedule ttsSchedule = ttsScheduleRepository.findAllByName(name);

        return entityToDto(ttsSchedule);
    }

    @Override
    public List<TTSSchedule> getFindById(Long ttsId) {
        return ttsScheduleRepository.findAllById(ttsId);
    }

    @Override
    public void deleteByTTSSchedule(Long ttsId) {
        ttsScheduleRepository.deleteById(ttsId);
    }

    @Override
    public void updateTTSSchedule(TTSScheduleDTO dto) {
        TTSSchedule ttsSchedule = TTSSchedule.builder()
                        .id(dto.getId())
                        .ttsId(dto.getTtsId())
                        .color(dto.getColor())
                        .isSucceed(dto.getIsSucceed())
                        .description(dto.getDescription())
                        .terminalGroupId(dto.getTerminalGroupId())
                        .terminalGroup(dto.getTerminalGroup())
                        .name(dto.getName())
                        .daysOfWeek(dto.getDaysOfWeek())
                        .startDate(LocalDateTime.parse(dto.getStartDate()))
                        .endDate(LocalDateTime.parse(dto.getEndDate()))
                        .registerDate(LocalDateTime.now(ZoneId.of("Asia/Seoul")))
                        .build();

        ttsScheduleRepository.save(ttsSchedule);
    }

    @Override
    public List<TTSSchedule> getTerminalGroupList(Long terminalGroup) {
        return ttsScheduleRepository.findByTerminalGroup(terminalGroup);
    }
}
