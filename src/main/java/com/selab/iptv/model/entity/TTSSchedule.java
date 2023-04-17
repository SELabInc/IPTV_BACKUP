package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class TTSSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TTSId")
    private Long ttsId;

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