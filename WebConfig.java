package com.example;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web Configuration for Travel Destination API
 * Handles CORS configuration and static resource serving for integrated frontend
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configure CORS (Cross-Origin Resource Sharing) settings
     * This allows the React frontend to communicate with the API endpoints
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                // Allow all origins (can be restricted to specific domains in production)
                .allowedOrigins("http://localhost:3000", "http://localhost:8080", "http://127.0.0.1:8080")
                // Allow specified HTTP methods
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // Allow all headers
                .allowedHeaders("*")
                // Allow credentials (cookies, authorization headers)
                .allowCredentials(true)
                // Maximum age of pre-flight requests (in seconds)
                .maxAge(3600);
    }
}
