package com.selab.iptv;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.annotation.PostConstruct;
import java.util.TimeZone;

@Slf4j
@EnableScheduling
//@EnableAspectJAutoProxy
@SpringBootApplication
public class IptvWebApplication {

    @Value("${spring.profiles.active:null}")
    private String activeProfile;

    @Value("${spring.profiles.include:null}")
    private String includedProfile;

    @Value("${server.port:8080}")
    private int serverPort;

    @Value("${server.timezone}")
    private String timezone;

    @PostConstruct
    public void postConstruct() {
        TimeZone.setDefault(TimeZone.getTimeZone(timezone));
        log.info("Server timezone: {}", timezone);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void printUriAfterStartup() {
        if (!activeProfile.equalsIgnoreCase("prod")) {
            log.info("[{}] Starting local server.\n - http://localhost:{} \n - http://localhost:{}/swagger-ui.html", activeProfile, serverPort, serverPort);
        }
    }

    @EventListener(ApplicationReadyEvent.class)
    public void printPropertiesAfterStartup() {
        log.info(String.format("SPRING PROPERTIES PROFILES INFO: active=%s, include=%s", activeProfile, includedProfile));
    }

    @Bean
    public ApplicationRunner getApplicationRunner() {
        return new ApplicationInitializer();
    }

    public static void main(String[] args) {
        SpringApplication.run(IptvWebApplication.class, args);
    }
}
