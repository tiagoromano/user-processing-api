package com.salsatechnology.userbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class UserBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserBackendApplication.class, args);
    }
}
