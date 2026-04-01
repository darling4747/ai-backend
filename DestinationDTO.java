package com.example.dto;

// Import Lombok annotations for reducing boilerplate
import lombok.AllArgsConstructor;
// Generates constructor with all fields as parameters
import lombok.Data;
// Generates getters, setters, toString, equals, hashCode
import lombok.NoArgsConstructor;
// Generates no-argument constructor

/**
 * Data Transfer Object (DTO) for Destination
 * 
 * DTOs are used to transfer data between layers (API <-> Client/Frontend)
 * Benefits:
 * - Separate API contract from database entity structure
 * - Hide sensitive fields from API responses
 * - Control what data is exposed to client
 * - Easier to version APIs without changing database schema
 * 
 * This DTO includes all public fields that should be exposed via REST API
 */
@Data
// Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor
// Lombok: generates constructor with no arguments
@AllArgsConstructor
// Lombok: generates constructor with all fields as parameters
public class DestinationDTO {
    
    /**
     * Unique identifier for the destination
     * Populated by database after creation
     */
    private Long id;
    
    /**
     * Name of the travel destination
     * Example: "Eiffel Tower", "Taj Mahal"
     */
    private String name;
    
    /**
     * Country/region where the destination is located
     * Example: "France", "India"
     */
    private String country;
    
    /**
     * Detailed description of what makes this destination special
     * Contains information about attractions, history, culture
     */
    private String description;
    
    /**
     * Estimated daily cost per person in USD
     * Null if cost information not available
     */
    private Double estimatedCost;
    
    /**
     * Best time of year to visit (season/months)
     * Example: "March to May" or "December to February"
     */
    private String bestSeason;
    
    /**
     * List of main attractions/activities
     * Can be comma-separated or JSON array in actual data
     */
    private String attractions;
    
    /**
     * User rating on scale of 1-5 (or 0-5)
     * Average rating from all visitors/users
     */
    private Double rating;
    
    /**
     * Total number of visitors who have visited this destination
     * Used for popularity statistics
     */
    private Integer visitorCount;
    
    /**
     * Flag to indicate if this is a popular/featured destination
     * Used for filtering and special display on homepage
     */
    private Boolean isPopular;
    
    /**
     * Timestamp when the destination was first added to the system
     * Stored as milliseconds since epoch (Unix timestamp)
     */
    private Long createdAt;
    
    /**
     * Timestamp when destination details were last modified
     * Updated automatically whenever any field changes
     */
    private Long updatedAt;
}
