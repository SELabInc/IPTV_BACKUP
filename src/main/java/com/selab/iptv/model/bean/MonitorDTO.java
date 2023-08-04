package com.selab.iptv.model.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MonitorDTO {

    private Long index;
    private Long terminalId;
    private String terminalName;
    private String scheduleName;
    private Integer tvStatus;
    private Integer led1;
    private Integer led2;
    private Integer cpu;
    private Integer tRam;
    private Integer uRam;
    private Integer tStorage;
    private Integer uStorage;
    private Boolean status;
    private LocalDateTime updateDate;

}
