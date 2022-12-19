package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RelayServer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Size(max = 45)
    @NotNull
    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Size(max = 300)
    @Column(name = "Description", length = 300)
    private String description;

    @Size(max = 15)
    @Column(name = "Ip", length = 15)
    private String ip;

    @Size(max = 15)
    @Column(name = "Gateway", length = 15)
    private String gateway;

    @Size(max = 15)
    @Column(name = "SubNetMask", length = 15)
    private String subNetMask;

    @Size(max = 15)
    @Column(name = "CommandPort", length = 15)
    private String commandPort;

    @Size(max = 15)
    @Column(name = "DataPort", length = 15)
    private String dataPort;

    @Size(max = 15)
    @Column(name = "MulticastIP", length = 15)
    private String multicastIP;

    @Size(max = 15)
    @Column(name = "MulticastPort", length = 15)
    private String multicastPort;

    @Size(max = 15)
    @Column(name = "MulticastAudioIP", length = 15)
    private String multicastAudioIP;

    @Size(max = 15)
    @Column(name = "MulticastAudioPort", length = 15)
    private String multicastAudioPort;

    @NotNull
    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

}