package com.akshaya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AkshayaApplication {

    public static void main(String[] args) {
        SpringApplication.run(AkshayaApplication.class, args);
        System.out.println("🚀 Akshaya Backend Server is running!");
        System.out.println("📊 Health check: http://localhost:8080/api/health");
    }
}

