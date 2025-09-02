package com.hexaware.SpringbootApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//annotation
@SpringBootApplication(scanBasePackages = {"com.hexaware"})
@EntityScan(basePackages = "com.hexaware.entity")
@EnableJpaRepositories(basePackages = "com.hexaware.repository")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
