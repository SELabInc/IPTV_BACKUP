package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Builder
@Setter
public class TerminalGroupForMp3Schedule {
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
    private LocalDateTime registerDate;

}