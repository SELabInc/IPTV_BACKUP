package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "PointOfContact")
public class PointOfContact {

    @Id
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TemplateId")
    private Long templateId;

    @Column(name = "TtsId")
    private Long ttsId;

    @Column(name = "Mp3Id")
    private Long mp3Id;

    @Column(name = "StreamingId")
    private Long streamingId;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    @Column(name = "ExpirationDate")
    private LocalDateTime expirationDate;

    @Column(name = "PointOfContactName")
    private String pointOfContactName;

    @Column(name = "Color")
    private String color;


}
