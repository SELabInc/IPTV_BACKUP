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
public class TTSTerminalGroupList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "TerminalGroupForScheduleGroupId")
    private Long terminalGroupForScheduleGroupId;

    @NotNull
    @Column(name = "TTSScheduleId", nullable = false)
    private Long ttsScheduleId;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;
}