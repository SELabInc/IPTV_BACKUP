package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.hibernate.annotations.DynamicInsert;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@DynamicInsert
public class Tv {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Column(name = "Brand", length = 50)
    private String brand;

    @Column(name = "ModelName", length = 50)
    private String modelName;

    @Column(name = "PowerOffData")
    private Integer powerOffData;

    @Column(name = "PowerOnData")
    private Integer powerOnData;

    @Column(name = "PowerReData")
    private Integer powerReData;

    @Column(name = "ChannelData")
    private Integer channelData;

    @Column(name = "ChannelReData")
    private Integer channelReData;

    @Column(name = "InputData")
    private Integer inputData;

    @Column(name = "InputReData")
    private Integer inputReData;

    @Column(name = "VolumeData")
    private Integer volumeData;

    @Column(name = "VolumeReData")
    private Integer volumeReData;

    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "Level", length = 50)
    private String level;

    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Column(name = "Temp3", length = 50)
    private String temp3;

    @OneToMany(mappedBy = "tv")
    @JsonIgnore
    private List<TelevisionControlUnit> televisionControlUnits = new ArrayList<>();

}