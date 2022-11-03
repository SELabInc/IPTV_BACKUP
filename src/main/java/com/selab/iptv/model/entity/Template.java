package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Builder
@Setter
public class Template {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Size(max = 300)
    @Column(name = "Description", length = 300)
    private String description;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "TypeId", nullable = false)
    private Type type;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

    @Column(name = "Part1")
    private Long part1;

    @Column(name = "Part2")
    private Long part2;

    @Column(name = "Part3")
    private Long part3;

    @Column(name = "Name")
    private String name;
}