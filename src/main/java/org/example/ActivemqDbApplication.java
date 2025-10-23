package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // включает работу @Scheduled
public class ActivemqDbApplication {
    public static void main(String[] args) {
        SpringApplication.run(ActivemqDbApplication.class, args);
    }
}

