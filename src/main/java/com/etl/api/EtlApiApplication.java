package com.etl.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EtlApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(EtlApiApplication.class, args);
    }
}