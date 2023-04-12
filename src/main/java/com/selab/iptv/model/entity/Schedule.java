package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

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
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    @Column(name = "StartDate", nullable = false)
    private LocalDateTime startDate;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    @Column(name = "EndDate", nullable = false)
    private LocalDateTime endDate;

    @Size(max = 300)
    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "Name")
    private String name;

    @NotNull
    @Column(name = "Color")
    private String color;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "IsSucceed")
    private String isSucceed;


    @Column(name = "DaysOfWeek")
    private String daysOfWeek;

    @Column(name = "TerminalGroup")
    private Long terminalGroup;

}