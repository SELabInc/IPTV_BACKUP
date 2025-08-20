package com.selab.iptv.model.entity.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public interface TerminalScheduleVO {

    Long getIndex();

    @Value("#{target.terminal.id}")
    Long getTerminalId();

    @Value("#{target.terminal.name}")
    String getTerminalName();

    String getScheduleName();

    String getTvStatus();

    Integer getLed1();

    Integer getLed2();

    Integer getCpu();

    Integer getTRam();

    Integer getURam();

    Integer getTStorage();

    Integer getUStorage();

    Boolean getStatus();

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+9")
    LocalDateTime getUpdateDate();
}
