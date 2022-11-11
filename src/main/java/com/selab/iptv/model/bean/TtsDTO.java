package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;


@Builder
@Data
public class TtsDTO {

    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    private LocalDateTime registerDate;

    private String contents;
    private Integer speed;
    private Integer voice;
    private String conversion;

}