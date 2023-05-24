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
import java.time.DayOfWeek;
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

        LocalDateTime today = LocalDateTime.now().plusDays(6);
        DayOfWeek dayOfWeek = today.getDayOfWeek();

        int dayOfWeekNumber = dayOfWeek.getValue();
        System.out.println(dayOfWeekNumber);  // 1 월 2 화 3 수 4 목 5 금 6 토 7 일
    }
}