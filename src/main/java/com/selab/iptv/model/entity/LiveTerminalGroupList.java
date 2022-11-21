package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Builder
@Setter
public class LiveTerminalGroupList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @Column(name = "TerminalGroupForLiveScheduleGroupId")
    private Long terminalGroupForLiveScheduleGroupId;

    @Column(name = "LiveScheduleId")
    private Long liveScheduleId;

    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

}