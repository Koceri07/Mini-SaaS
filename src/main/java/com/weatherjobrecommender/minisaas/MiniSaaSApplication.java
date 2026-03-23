package com.weatherjobrecommender.minisaas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

//@EnableCaching
@SpringBootApplication
public class MiniSaaSApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiniSaaSApplication.class, args);
    }

}
