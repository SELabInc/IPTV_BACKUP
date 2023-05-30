package com.selab.iptv.model.bean;

import com.selab.iptv.model.entity.Tv;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TvDTO {

    private Long id;

    private String name;

    private String brand;

    private String modelName;

    private String level;

    private Integer powerOffData;

    private Integer powerOnData;

    private Integer powerReData;

    private Integer channelData;

    private Integer channelReData;

    private Integer inputData;

    private Integer inputReData;

    private Integer volumeData;

    private Integer volumeReData;

    private LocalDateTime registerDate;


    public static TvDTO entityToDTO(Tv tv) {
        return TvDTO.builder()
                .id(tv.getId())
                .name(tv.getName())
                .brand(tv.getBrand())
                .modelName(tv.getModelName())
                .powerOffData(tv.getPowerOffData())
                .powerOnData(tv.getPowerOnData())
                .powerReData(tv.getPowerReData())
                .channelData(tv.getChannelData())
                .channelReData(tv.getChannelReData())
                .inputData(tv.getInputData())
                .inputReData(tv.getInputReData())
                .volumeData(tv.getVolumeData())
                .volumeReData(tv.getVolumeReData())
                .registerDate(tv.getRegisterDate())
                .level(tv.getLevel())
                .build();
    }

    public Tv dtoToEntity() {
        return Tv.builder()
                .name(this.name)
                .brand(this.getBrand())
                .modelName(this.getModelName())
                .powerOffData(this.getPowerOffData())
                .powerOnData(this.getPowerOnData())
                .powerReData(this.getPowerReData())
                .channelData(this.getChannelData())
                .channelReData(this.getChannelReData())
                .inputData(this.getInputData())
                .inputReData(this.getInputReData())
                .volumeData(this.getVolumeData())
                .volumeReData(this.getVolumeReData())
                .registerDate(this.getRegisterDate())
                .level(this.getLevel())
                .build();
    }

}
