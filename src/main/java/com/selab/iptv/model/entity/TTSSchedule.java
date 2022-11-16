package com.selab.iptv.model.entity;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
public class TTSSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TTSId")
    private Long tTSId;

    @Column(name = "TerminalGroupId")
    private Long terminalGroupId;

    @NotNull
    @Column(name = "StartDate", nullable = false)
    private LocalDateTime startDate;

    @NotNull
    @Column(name = "EndDate", nullable = false)
    private LocalDateTime endDate;

    @Size(max = 300)
    @Column(name = "Description", length = 300)
    private String description;

    @NotNull
    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @NotNull
    @Column(name = "IsSucceed", nullable = false, length = 10)
    private String isSucceed;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    public TTSSchedule() {

    }
}