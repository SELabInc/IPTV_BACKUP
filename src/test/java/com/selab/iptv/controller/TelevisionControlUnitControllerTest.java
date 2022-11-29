package com.selab.iptv.controller;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
@Slf4j
class TelevisionControlUnitControllerTest {

    @Autowired
    MockMvc mockMvc;

    @PersistenceContext
    EntityManager em;

    @Test
    void test() throws Exception {
        mockMvc.perform(delete("/televisionControlUnit/groupDelete/15"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void dateTest() {
        String strDate = "2022-11-22T10:19";

        LocalDateTime loc = LocalDateTime.parse(strDate);

        Instant instant = loc.toInstant(ZoneOffset.UTC);
//        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.KOREA);
//        LocalDateTime ldt = LocalDateTime.parse(dto.getStartDate(), f);
    }
}