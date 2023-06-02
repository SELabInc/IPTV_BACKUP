package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.Instant;

@Entity
@Builder
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContentGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "TemplatePartId")
    private Long templatePartId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ContentId")
    private Content content;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

}