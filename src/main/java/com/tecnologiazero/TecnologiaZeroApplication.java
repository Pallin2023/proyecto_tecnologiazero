package com.tecnologiazero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication


@EnableScheduling
public class TecnologiaZeroApplication {
    public static void main(String[] args) {
        SpringApplication.run(TecnologiaZeroApplication.class, args);
    }
}
