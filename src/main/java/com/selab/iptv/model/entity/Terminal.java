package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Terminal", schema = "IptvDB")
public class Terminal {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "Id")
    private long id;
    @Basic
    @Column(name = "Name")
    private String name;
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
    @Column(name = "Mac")
    private String mac;
    @Basic
    @Column(name = "MainServerId")
    private long mainServerId;
    @Basic
    @Column(name = "DestServerId")
    private long destServerId;
    @Basic
    @Column(name = "RelayServerId")
    private long relayServerId;
    @Basic
    @Column(name = "TcuGroupId")
    private long tcuGroupId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AcuId")
    private AudioControlUnit audioControlUnit;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TerminalGroupId")
    private TerminalGroup terminalGroup;

    @Column(name = "Status")
    private long status;
    @Basic
    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;
    @Column(name = "Temp1")
    private String temp1;
    @Basic
    @Column(name = "Temp2")
    private String temp2;
    @Basic
    @Column(name = "Temp3")
    private String temp3;
    @Column(name = "Description")
    private String description;

}
