package com.selab.iptv.model.bean;

import lombok.Builder;
import lombok.Data;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;


@Builder
@Data
public class StreamingDTO {

    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    private LocalDateTime registerDate;

    private Integer port;

    private String protocol;

    private String ip;
}
