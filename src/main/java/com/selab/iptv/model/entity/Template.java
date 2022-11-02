package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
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

    @Size(max = 50)
    @Column(name = "Part1")
    private Long part1;

    @Size(max = 50)
    @Column(name = "Part2")
    private Long part2;

    @Size(max = 50)
    @Column(name = "Part3")
    private Long part3;
}