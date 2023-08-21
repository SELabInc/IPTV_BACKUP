package com.selab.iptv.model.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Builder
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TerminalGroupForPointOfContact {

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "TerminalGroupId")
    private Long terminalGroupId;

    @NotNull
    @Column(name = "RegisterDate")
    private LocalDateTime registerDate;

}