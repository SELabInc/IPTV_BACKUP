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
@Table(name = "AudioControlUnit", schema = "IptvDB")
public class AudioControlUnit {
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
    @Column(name = "PortName")
    private String portName;
    @Basic
    @Column(name = "BaudRate")
    private Integer baudRate;
    @Basic
    @Column(name = "DataBit")
    private Integer dataBit;
    @Basic
    @Column(name = "ParityBit")
    private Integer parityBit;
    @Basic
    @Column(name = "StopBit")
    private Integer stopBit;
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
