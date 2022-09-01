package com.selab.iptv.model.entity;

import javax.persistence.*;
import java.time.Instant;

@Entity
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
    private Instant registerDate;

    @Column(name = "Temp1", length = 50)
    private String temp1;

    @Column(name = "Temp2", length = 50)
    private String temp2;

    @Column(name = "Temp3", length = 50)
    private String temp3;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Integer getPowerOffData() {
        return powerOffData;
    }

    public void setPowerOffData(Integer powerOffData) {
        this.powerOffData = powerOffData;
    }

    public Integer getPowerOnData() {
        return powerOnData;
    }

    public void setPowerOnData(Integer powerOnData) {
        this.powerOnData = powerOnData;
    }

    public Integer getPowerReData() {
        return powerReData;
    }

    public void setPowerReData(Integer powerReData) {
        this.powerReData = powerReData;
    }

    public Integer getChannelData() {
        return channelData;
    }

    public void setChannelData(Integer channelData) {
        this.channelData = channelData;
    }

    public Integer getChannelReData() {
        return channelReData;
    }

    public void setChannelReData(Integer channelReData) {
        this.channelReData = channelReData;
    }

    public Integer getInputData() {
        return inputData;
    }

    public void setInputData(Integer inputData) {
        this.inputData = inputData;
    }

    public Integer getInputReData() {
        return inputReData;
    }

    public void setInputReData(Integer inputReData) {
        this.inputReData = inputReData;
    }

    public Integer getVolumeData() {
        return volumeData;
    }

    public void setVolumeData(Integer volumeData) {
        this.volumeData = volumeData;
    }

    public Integer getVolumeReData() {
        return volumeReData;
    }

    public void setVolumeReData(Integer volumeReData) {
        this.volumeReData = volumeReData;
    }

    public Instant getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(Instant registerDate) {
        this.registerDate = registerDate;
    }

    public String getTemp1() {
        return temp1;
    }

    public void setTemp1(String temp1) {
        this.temp1 = temp1;
    }

    public String getTemp2() {
        return temp2;
    }

    public void setTemp2(String temp2) {
        this.temp2 = temp2;
    }

    public String getTemp3() {
        return temp3;
    }

    public void setTemp3(String temp3) {
        this.temp3 = temp3;
    }

}