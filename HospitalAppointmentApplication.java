package com.healthcare.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 🏥 Hospital Appointment Booking System
 *
 * Main entry point for the Spring Boot application.
 *
 * @SpringBootApplication combines:
 *   - @Configuration       → marks this as a config class
 *   - @EnableAutoConfiguration → auto-configures Spring Boot
 *   - @ComponentScan       → scans all components in this package
 */
@SpringBootApplication
public class HospitalAppointmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalAppointmentApplication.class, args);
    }
}
