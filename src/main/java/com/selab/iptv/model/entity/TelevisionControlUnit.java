package com.selab.iptv.model.entity;

import lombok.*;
import org.hibernate.annotations.DynamicInsert;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@DynamicInsert
public class TelevisionControlUnit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "Ip", length = 15)
    private String ip;

    @Column(name = "GateWay", length = 15)
    private String gateWay;

    @Column(name = "SubNetMask", length = 15)
    private String subNetMask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "GroupId")
    private TelevisionControlUnitGroup group;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TvId")
    private Tv tv;

    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "Temp1", length = 50)
    private String temp1;

    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Column(name = "Temp3", length = 50)
    private String temp3;
}