package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class TemplateForSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "GroupId")
    private Long groupId;

    @Column(name = "TemplateId")
    private Long templateId;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;
}