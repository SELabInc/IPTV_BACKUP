package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "TelevisionControlUnit", schema = "IptvDB")
public class TelevisionControlUnit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "Id")
    private long id;
    @Basic
    @Column(name = "Name")
    private String name;
    @Basic
    @Column(name = "Description")
    private String description;
    @Basic
    @Column(name = "Ip")
    private String ip;
    @Basic
    @Column(name = "Gateway")
    private String gateway;
    @Basic
    @Column(name = "SubNetMask")
    private String subNetMask;
    @Basic
    @Column(name = "GroupId")
    private Integer groupId;
    @Basic
    @Column(name = "TvId")
    private Integer tvId;
    @Basic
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
