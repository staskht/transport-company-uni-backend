package com.transport.transportcompany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TransportCompanyApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransportCompanyApplication.class, args);
    }

}
