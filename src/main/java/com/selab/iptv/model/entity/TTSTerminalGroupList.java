package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TTSTerminalGroupList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    private Long terminalGroupForScheduleGroupId;

    @NotNull
    private Long ttsScheduleId;

    @NotNull
    private LocalDateTime registerDate;
}