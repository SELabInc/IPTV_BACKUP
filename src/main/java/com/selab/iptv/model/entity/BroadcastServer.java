package com.selab.iptv.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastServer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @Size(max = 15)
    @Column(name = "Ip", length = 15)
    private String ip;

    @Size(max = 15)
    @Column(name = "Gateway", length = 15)
    private String gateway;

    @Size(max = 15)
    @Column(name = "SubNatMask", length = 15)
    private String subNatMask;

    @Size(max = 15)
    @Column(name = "ManagementServerPort", length = 15)
    private String managementServerPort;

    @Size(max = 15)
    @Column(name = "CommandPort", length = 15)
    private String commandPort;

    @Size(max = 15)
    @Column(name = "DataPort", length = 15)
    private String dataPort;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

}