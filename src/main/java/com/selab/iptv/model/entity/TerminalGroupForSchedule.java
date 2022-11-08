package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.Instant;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class TerminalGroupForSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "GroupId")
    private Long groupId;

    @Column(name = "TerminalGroupId")
    private Long terminalGroupId;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;
}