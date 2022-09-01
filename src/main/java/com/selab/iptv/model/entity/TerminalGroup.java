package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "TerminalGroup", schema = "IptvDB")
public class TerminalGroup {
    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Basic
    @Column(name = "Name")
    private String name;
    @Basic
    @Column(name = "Description")
    private String description;
    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;
    @Basic
    @Column(name = "Temp1")
    private String temp1;
    @Basic
    @Column(name = "Temp2")
    private String temp2;
    @Basic
    @Column(name = "Temp3")
    private String temp3;
}
