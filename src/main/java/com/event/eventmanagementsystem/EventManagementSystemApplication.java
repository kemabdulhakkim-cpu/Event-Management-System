package com.event.eventmanagementsystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EventManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventManagementSystemApplication.class, args);
    }

    /**
     * This method runs custom code immediately after the application starts up.
     * We use it to print the access links to the console.
     */
    @Bean
    public CommandLineRunner runner() {
        return args -> {
            System.out.println("-----------------------------------------------------------------");
            System.out.println("✨ Event Management System is Ready! Access Links Below: ✨");
            System.out.println("Home Page:        http://localhost:8080");
            System.out.println("Event List UI:    http://localhost:8080/events/list"); // NEW LINK ADDED
            System.out.println("API Endpoint:     http://localhost:8080/api/events");
            System.out.println("H2 Console:       http://localhost:8080/h2-console");
            System.out.println("-----------------------------------------------------------------");
        };
    }
}
