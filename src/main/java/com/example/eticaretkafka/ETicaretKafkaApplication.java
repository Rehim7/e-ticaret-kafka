package com.example.eticaretkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ETicaretKafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ETicaretKafkaApplication.class, args);
    }

}
