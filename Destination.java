package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Destination Entity Class
 * Represents a travel destination record in the database
 * Uses Hibernate/JPA annotations for ORM mapping
 */
@Entity
// Marks this class as a persistent entity that maps to a database table
@Table(name = "destinations")
// Specifies the table name in the database
@Data
// Lombok annotation generating boilerplate code (getters, setters, toString, equals, hashCode)
@NoArgsConstructor
// Lombok annotation generating a no-argument constructor
@AllArgsConstructor
// Lombok annotation generating a constructor with all fields as parameters
public class Destination {
    
    /**
     * Unique identifier for each destination
     * Auto-incremented primary key
     */
    @Id
    // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Configures auto-increment behavior (database will auto-generate IDs)
    private Long id;
    
    /**
     * Name of the destination (e.g., "Paris", "Tokyo")
     * Required field that cannot be blank
     */
    @NotBlank(message = "Destination name is required")
    // Validates that name is not blank (with custom error message)
    @Column(name = "name", nullable = false, length = 100)
    // Database column definition: not nullable, max 100 characters
    private String name;
    
    /**
     * Geographical location/country of the destination
     * Required field for categorization
     */
    @NotBlank(message = "Country is required")
    // Validation to ensure country is provided
    @Column(name = "country", nullable = false, length = 100)
    // Database column: not nullable, max 100 characters
    private String country;
    
    /**
     * Detailed description of the destination
     * Can contain information about attractions, climate, etc.
     */
    @Column(name = "description", columnDefinition = "TEXT")
    // "TEXT" type in MySQL allows longer text content (up to 65,535 characters)
    private String description;
    
    /**
     * Estimated cost for visiting per person in USD
     * Null if cost information is not available
     */
    @Column(name = "estimated_cost")
    // Database column for storing numerical cost values
    private Double estimatedCost;
    
    /**
     * Best time/season to visit the destination
     * Example: "December to February"
     */
    @Column(name = "best_season", length = 100)
    // Database column: max 100 characters for season information
    private String bestSeason;
    
    /**
     * Main attractions and things to do at the destination
     * Stored as JSON or comma-separated values
     */
    @Column(name = "attractions", columnDefinition = "TEXT")
    // TEXT type for storing lengthy attraction lists
    private String attractions;
    
    /**
     * Rating of the destination (1-5 scale)
     * Null if not rated yet
     */
    @Column(name = "rating")
    // Column for storing decimal rating values (0.0 - 5.0)
    private Double rating;
    
    /**
     * Number of visitors/tourists visited this destination
     * Used for statistics and popularity tracking
     */
    @Column(name = "visitor_count")
    // Column for storing visitor count statistics
    private Integer visitorCount;
    
    /**
     * Flag indicating if destination is popular/featured
     * Useful for filtering and displaying featured destinations
     */
    @Column(name = "is_popular")
    // Boolean column to mark popular destinations
    private Boolean isPopular = false;
    // Default value is false if not specified
    
    /**
     * Timestamp when the destination record was created
     * Automatically set by database
     */
    @Column(name = "created_at", updatable = false)
    // "updatable = false" prevents modification after creation
    private Long createdAt;
    
    /**
     * Timestamp when the destination record was last updated
     * Automatically updated on every modification
     */
    @Column(name = "updated_at")
    // Automatically updated whenever the entity is modified
    private Long updatedAt;
    
    /**
     * JPA Lifecycle Hook - executes before saving to database
     * Used for setting timestamps
     */
    @PrePersist
    // Executes this method once before first INSERT into database
    protected void onCreate() {
        // Set current timestamp in milliseconds as creation time
        this.createdAt = System.currentTimeMillis();
        // Set same timestamp as last update time
        this.updatedAt = System.currentTimeMillis();
    }
    
    /**
     * JPA Lifecycle Hook - executes before updating in database
     * Used for updating modification timestamp
     */
    @PreUpdate
    // Executes this method before UPDATE query
    protected void onUpdate() {
        // Update the last modified timestamp to current time
        this.updatedAt = System.currentTimeMillis();
    }
}
