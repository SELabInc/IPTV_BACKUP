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
public class Mp3TerminalGroupList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @Column(name = "TerminalGroupForMp3ScheduleGroupId")
    private Long terminalGroupForMp3ScheduleGroupId;

    @Column(name = "MP3ScheduleId")
    private Long mP3ScheduleId;

    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

}