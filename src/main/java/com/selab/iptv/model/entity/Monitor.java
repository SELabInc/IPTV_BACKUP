package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "Monitor")
public class Monitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Index", nullable = false)
    private Long index;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TerminalId")
    private Terminal terminal;

    @Column(name = "ScheduleName")
    private String scheduleName;

    @Column(name="Cpu")
    private Integer cpu;

    @Column(name="TVStatus")
    private String tvStatus;

    @Column(name ="LED1")
    private Integer led1;

    @Column(name ="LED2")
    private Integer led2;

    @Column(name="Tcpu")
    private Integer tCpu;

    @Column(name="Tram")
    private Integer tRam;

    @Column(name="Uram")
    private Integer uRam;

    @Column(name="Tstorage")
    private Integer tStorage;

    @Column(name="Ustorage")
    private Integer uStorage;

    @Column(name = "Status")
    private Boolean status;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    @Column(name = "UpdateDate", nullable = false)
    private LocalDateTime updateDate;

    public Long getTerminalId() {
        return terminal.getId();
    }
}
