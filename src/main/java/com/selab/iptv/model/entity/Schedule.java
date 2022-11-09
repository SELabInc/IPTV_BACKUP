package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TemplateId")
    private Long templateId;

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

    @Column(name = "Name")
    private String name;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "IsSucceed")
    private String isSucceed;

}