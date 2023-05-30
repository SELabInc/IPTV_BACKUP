package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.hibernate.annotations.DynamicInsert;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Setter
@DynamicInsert
@Builder @AllArgsConstructor(access = AccessLevel.PROTECTED) @NoArgsConstructor(access = AccessLevel.PROTECTED)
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
    private Integer powerOffData;
    private Integer powerOnData;
    private Integer powerReData;
    private Integer channelData;
    private Integer channelReData;
    private Integer inputData;
    private Integer inputReData;
    private Integer volumeData;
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