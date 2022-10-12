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
@Table(name = "Terminal", schema = "IptvDB")
public class Terminal {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "Id")
    private long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Ip")
    private String ip;

    @Column(name = "Gateway")
    private String gateWay;

    @Column(name = "SubNetMask")
    private String subNetMask;

    @Column(name = "Mac")
    private String mac;

    @Column(name = "MainServerId")
    private Long mainServerId;

    @Column(name = "DestServerId")
    private Long destServerId;

    @Column(name = "RelayServerId")
    private Long relayServerId;

    @Column(name = "TcuId")
    private Long tcuId;  //todo televisionControlUnit 으로 변경
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AcuId")
    private AudioControlUnit audioControlUnit;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TerminalGroupId")
    private TerminalGroup terminalGroup;

    @Column(name = "Status")
    private Long status;

    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

    @Column(name = "Temp1")
    private String temp1;

    @Column(name = "Temp2")
    private String temp2;

    @Column(name = "Temp3")
    private String temp3;

    @Column(name = "Description")
    private String description;

}
