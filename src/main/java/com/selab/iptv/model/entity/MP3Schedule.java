package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Builder
@Setter
public class MP3Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Mp3Id")
    private Long mp3Id;

    @Column(name = "TerminalGroupId")
    private Long terminalGroupId;

    @Column(name = "StartDate")
    private LocalDateTime startDate;

    @Column(name = "EndDate")
    private LocalDateTime endDate;

    @Column(name = "Description")
    private String description;

    @Column(name = "Name")
    private String name;

    @Column(name = "IsSucceed")
    private String isSucceed;

    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

    @Column(name = "Color")
    private String color;

    @Column(name = "DaysOfWeek")
    private String daysOfWeek;

    @Column(name= "TerminalGroup")
    private Long terminalGroup;
}