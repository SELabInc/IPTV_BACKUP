package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Builder
@AllArgsConstructor
@Entity(name = "TTS")
public class Tts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "Contents")
    private String contents;

    @Column(name = "Speed")
    private Integer speed;

    @Column(name = "Conversion")
    private String conversion;

    @Column(name = "Voice")
    private Integer voice;



}