package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class TerminalGroupList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @Column(name = "TerminalGroupForScheduleGroupId")
    private Long terminalGroupForScheduleGroupId;

    @NotNull
    @Column(name = "ScheduleId", nullable = false)
    private Long scheduleId;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

}