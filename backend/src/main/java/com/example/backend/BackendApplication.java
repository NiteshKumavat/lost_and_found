package com.example.backend;

import com.example.backend.config.EnvLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        EnvLoader.load();
        SpringApplication.run(BackendApplication.class, args);
    }

}
