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
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PartId", nullable = false)
    private Part part;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private Instant registerDate;

    @Size(max = 50)
    @Column(name = "Temp1", length = 50)
    private String temp1;

    @Size(max = 50)
    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Size(max = 50)
    @Column(name = "Temp3", length = 50)
    private String temp3;
}