package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;

@Entity
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContentsList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description", length = 300)
    private String description;


    @Column(name = "ContentSort")
    private Long contentSort;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

    @Column(name = "TemplateId")
    private Long templateId;

    @Column(name = "ContentGroupId")
    private Long contentGroupId;


}