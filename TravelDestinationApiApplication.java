package com.example;

// Import Spring Boot application annotation
import org.springframework.boot.SpringApplication;
// Spring Boot bootstrap class
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Enables auto-configuration, component scanning, and configuration

/**
 * TravelDestinationApiApplication
 * 
 * Main entry point for the Spring Boot application
 * 
 * This class is responsible for:
 * - Starting the Spring Boot application
 * - Enabling auto-configuration (database, services, etc.)
 * - Component scanning (finding @Service, @Repository, @Controller classes)
 * - Running the embedded Tomcat server
 */
@SpringBootApplication
// Spring annotation that enables:
// @EnableAutoConfiguration: auto-configures beans based on classpath and properties
// @ComponentScan: scans for @Component, @Service, @Repository, @Controller classes in this package
// @Configuration: marks this class as a configuration class
public class TravelDestinationApiApplication {
    
    /**
     * Main method - entry point for Java application
     * 
     * @param args - Command line arguments (not used in this app)
     */
    public static void main(String[] args) {
        // SpringApplication.run() starts the Spring Boot application
        // It initializes the Spring ApplicationContext and starts the embedded Tomcat server
        SpringApplication.run(TravelDestinationApiApplication.class, args);
        
        // Application runs on http://localhost:8080
        // Swagger/API docs available at http://localhost:8080/api/destinations
    }
}
