package com.app.quantitymeasurement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class QuantityMeasurementAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(QuantityMeasurementAppApplication.class, args);

        System.out.println("========================================");
        System.out.println(" Quantity Measurement App Started!");
        System.out.println("========================================");

        // Correct Swagger URL for Springdoc 2.x
        System.out.println(" Swagger UI:");
        System.out.println(" http://localhost:8080/swagger-ui/index.html");

        // H2 Console
        System.out.println(" H2 Console:");
        System.out.println(" http://localhost:8080/h2-console");

        // Actuator
        System.out.println(" Actuator Health:");
        System.out.println(" http://localhost:8080/actuator/health");

        System.out.println("========================================");
    }
}