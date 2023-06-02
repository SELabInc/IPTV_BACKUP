package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.selab.iptv.model.bean.ScheduleDTO;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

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
@Table(name = "Schedules")
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TemplateId")
    private Long templateId;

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

    public void changeInfo(ScheduleDTO dto) {
        this.color = dto.getColor();
        this.description = dto.getDescription();
        this.name = dto.getName();
        this.daysOfWeek = dto.getDaysOfWeek();
        this.startDate = LocalDateTime.parse(dto.getStartDate());
        this.endDate = LocalDateTime.parse(dto.getEndDate());

    }

}