package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;


@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "Streaming")
public class Streaming {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long id;

    @Column(name = "Name", nullable = false, length = 45)
    private String name;

    @Column(name = "Description", length = 300)
    private String description;

    @Column(name = "RegisterDate", nullable = false)
    private LocalDateTime registerDate;

    @Column(name = "Port", nullable = false)
    private Integer port;

    @Column(name = "Protocol", nullable = false)
    private String protocol;

    @Column(name = "Ip", nullable = false)
    private String ip;
}
