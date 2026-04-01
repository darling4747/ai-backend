package com.example.controller;

// Import required classes
import com.example.dto.DestinationDTO;
// Data Transfer Object for API communication
import com.example.service.DestinationService;
// Service layer with business logic
import lombok.RequiredArgsConstructor;
// Lombok annotation for auto-generating constructor
import org.springframework.http.HttpStatus;
// HTTP status codes (200 OK, 201 CREATED, etc.)
import org.springframework.http.ResponseEntity;
// Wrapper for HTTP response with status and body
import org.springframework.web.bind.annotation.*;
// Springs REST annotations for routing and mapping

import java.util.HashMap;
// For creating response objects
import java.util.List;
// For List collections
import java.util.Map;
// For key-value data structures

/**
 * DestinationController
 * 
 * REST API Controller for Travel Destination Management
 * Controllers are responsible for:
 * - Handling HTTP requests from frontend/clients
 * - Routing requests to appropriate service methods
 * - Returning HTTP responses with appropriate status codes
 * - Managing request/response mappings
 * 
 * RESTful conventions:
 * - GET: retrieve data
 * - POST: create new data
 * - PUT: update existing data
 * - DELETE: remove data
 */
@RestController
// Spring annotation marking this class as a REST controller
// Automatically serializes return values to JSON
@RequestMapping("/api/destinations")
// Base URL path for all endpoints in this controller
// All endpoints will start with http://localhost:8080/api/destinations
@RequiredArgsConstructor
// Lombok: generates constructor for dependency injection
@CrossOrigin(origins = "http://localhost:3000")
// Enable CORS (Cross-Origin Resource Sharing) for React frontend
// Allows requests from React app running on localhost:3000
public class DestinationController {
    
    /**
     * Service dependency for business logic
     * Spring automatically injects this via constructor
     */
    private final DestinationService destinationService;
    
    /**
     * ENDPOINT: CREATE a new destination
     * HTTP Method: POST
     * URL: http://localhost:8080/api/destinations
     * Request Body: JSON with destination details
     * 
     * @param destinationDTO - Takes JSON payload and converts to DestinationDTO
     * @return Created destination with generated ID and HTTP 201 status
     */
    @PostMapping
    // Maps HTTP POST requests to /api/destinations to this method
    public ResponseEntity<DestinationDTO> createDestination(@RequestBody DestinationDTO destinationDTO) {
        // @RequestBody: Spring automatically deserializes JSON request body to DestinationDTO object
        
        // Call service layer to perform business logic and save to database
        DestinationDTO createdDestination = destinationService.createDestination(destinationDTO);
        
        // Return HTTP 201 CREATED status with created destination in response body
        return ResponseEntity
            .status(HttpStatus.CREATED)
            // HttpStatus.CREATED = 201 response code (indicates successful resource creation)
            .body(createdDestination);
            // body(): includes the DestinationDTO in the response body (auto-serialized to JSON)
    }
    
    /**
     * ENDPOINT: GET all destinations
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations
     * 
     * @return List of all destinations and HTTP 200 status
     */
    @GetMapping
    // Maps HTTP GET requests to /api/destinations
    public ResponseEntity<List<DestinationDTO>> getAllDestinations() {
        // Get all destinations from service layer
        List<DestinationDTO> destinations = destinationService.getAllDestinations();
        
        // Return with HTTP 200 OK status (default for successful GET)
        return ResponseEntity.ok(destinations);
        // ok(): shorthand for status(HttpStatus.OK)
    }
    
    /**
     * ENDPOINT: GET a single destination by ID
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/{id}
     * Example: http://localhost:8080/api/destinations/5
     * 
     * @param id - Destination ID from URL path (extracted by Spring)
     * @return Single destination or 404 if not found
     */
    @GetMapping("/{id}")
    // Maps GET requests to /api/destinations/{id}
    // {id} is a path variable - extracted from the URL
    public ResponseEntity<DestinationDTO> getDestinationById(@PathVariable Long id) {
        // @PathVariable: Spring extracts the {id} from URL and passes it to this parameter
        // Long: Spring automatically converts the ID from string to Long
        
        // Query service for the destination
        DestinationDTO destination = destinationService.getDestinationById(id);
        
        // Check if destination was found
        if (destination != null) {
            // If found, return with HTTP 200 OK
            return ResponseEntity.ok(destination);
        } else {
            // If not found, return HTTP 404 NOT FOUND
            return ResponseEntity.notFound().build();
            // notFound(): creates 404 response
            // build(): creates response without body
        }
    }
    
    /**
     * ENDPOINT: UPDATE an existing destination
     * HTTP Method: PUT
     * URL: http://localhost:8080/api/destinations/{id}
     * Example: http://localhost:8080/api/destinations/5
     * 
     * @param id - Destination ID to update
     * @param destinationDTO - New destination data
     * @return Updated destination or 404 if not found
     */
    @PutMapping("/{id}")
    // Maps HTTP PUT requests to /api/destinations/{id}
    // PUT is used for updating existing resources (idempotent operation)
    public ResponseEntity<DestinationDTO> updateDestination(
        @PathVariable Long id,
        // Extract ID from URL path
        @RequestBody DestinationDTO destinationDTO
        // Extract request body JSON
    ) {
        // Call service to update the destination
        DestinationDTO updatedDestination = destinationService.updateDestination(id, destinationDTO);
        
        // Check if update was successful (destination existed)
        if (updatedDestination != null) {
            // Return updated destination with HTTP 200 OK
            return ResponseEntity.ok(updatedDestination);
        } else {
            // Return 404 if destination not found
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * ENDPOINT: DELETE a destination
     * HTTP Method: DELETE
     * URL: http://localhost:8080/api/destinations/{id}
     * Example: http://localhost:8080/api/destinations/5
     * 
     * @param id - Destination ID to delete
     * @return HTTP 204 NO CONTENT if successful, 404 if not found
     */
    @DeleteMapping("/{id}")
    // Maps HTTP DELETE requests to /api/destinations/{id}
    // DELETE is used for removing resources
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        // @PathVariable: extract ID from URL
        // ResponseEntity<Void>: indicates response with no body content
        
        // Call service to delete the destination
        boolean deleted = destinationService.deleteDestination(id);
        
        // Check if deletion was successful
        if (deleted) {
            // Return HTTP 204 NO CONTENT (successful deletion)
            return ResponseEntity.noContent().build();
            // noContent(): 204 response (successful operation, no content to return)
        } else {
            // Return 404 if destination not found
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * ENDPOINT: GET destinations filtered by country
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/country/{country}
     * Example: http://localhost:8080/api/destinations/country/France
     * 
     * @param country - Country name to filter by
     * @return List of destinations in that country
     */
    @GetMapping("/country/{country}")
    // Maps GET requests to /api/destinations/country/{country}
    // Note: More specific paths should be defined before less specific ones
    public ResponseEntity<List<DestinationDTO>> getDestinationsByCountry(@PathVariable String country) {
        // Extract country from URL path
        List<DestinationDTO> destinations = destinationService.getDestinationsByCountry(country);
        return ResponseEntity.ok(destinations);
    }
    
    /**
     * ENDPOINT: SEARCH destinations by keyword
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/search?keyword=beach
     * Query parameter: keyword (passed after ? in URL)
     * 
     * @param keyword - Search term (extracted from query string)
     * @return List of matching destinations
     */
    @GetMapping("/search")
    // Maps GET requests to /api/destinations/search
    public ResponseEntity<List<DestinationDTO>> searchDestinations(
        @RequestParam String keyword
        // @RequestParam: extracts query parameter from URL (?keyword=value)
    ) {
        // Call service to search with keyword
        List<DestinationDTO> destinations = destinationService.searchDestinations(keyword);
        return ResponseEntity.ok(destinations);
    }
    
    /**
     * ENDPOINT: GET top-rated destinations
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/top-rated?rating=4.0
     * 
     * @param rating - Minimum rating threshold (default 4.0 if not provided)
     * @return List of highly-rated destinations
     */
    @GetMapping("/top-rated")
    // Maps GET requests to /api/destinations/top-rated
    public ResponseEntity<List<DestinationDTO>> getTopRatedDestinations(
        @RequestParam(defaultValue = "4.0") Double rating
        // @RequestParam: extracts query parameter
        // defaultValue: if parameter not provided, use 4.0
    ) {
        // Call service to get top-rated destinations
        List<DestinationDTO> destinations = destinationService.getTopRatedDestinations(rating);
        return ResponseEntity.ok(destinations);
    }
    
    /**
     * ENDPOINT: GET popular destinations
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/popular
     * 
     * @return List of destinations marked as popular
     */
    @GetMapping("/popular")
    // Maps GET requests to /api/destinations/popular
    public ResponseEntity<List<DestinationDTO>> getPopularDestinations() {
        // Call service to fetch popular destinations
        List<DestinationDTO> destinations = destinationService.getPopularDestinations();
        return ResponseEntity.ok(destinations);
    }
    
    /**
     * ENDPOINT: GET destinations sorted by visitor count
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/by-popularity
     * 
     * @return List of destinations ordered by visitor count (most visited first)
     */
    @GetMapping("/by-popularity")
    // Maps GET requests to /api/destinations/by-popularity
    public ResponseEntity<List<DestinationDTO>> getDestinationsByPopularity() {
        // Call service to get destinations sorted by visitor count
        List<DestinationDTO> destinations = destinationService.getDestinationsByPopularity();
        return ResponseEntity.ok(destinations);
    }
    
    /**
     * ENDPOINT: Increment visitor count (MORE MENU - View Action)
     * HTTP Method: POST
     * URL: http://localhost:8080/api/destinations/{id}/increment-visitors
     * 
     * @param id - Destination ID to increment for
     * @return Response message with HTTP 200 status
     */
    @PostMapping("/{id}/increment-visitors")
    // Maps POST requests to /api/destinations/{id}/increment-visitors
    public ResponseEntity<Map<String, String>> incrementVisitorCount(@PathVariable Long id) {
        // Call service to increment visitor count
        destinationService.incrementVisitorCount(id);
        
        // Create response message
        Map<String, String> response = new HashMap<>();
        // HashMap: key-value data structure for response
        response.put("message", "Visitor count incremented successfully");
        // put(): add key-value pair to map
        
        // Return success response with HTTP 200 OK
        return ResponseEntity.ok(response);
    }
    
    /**
     * ENDPOINT: Rate a destination (MORE MENU - Rate Action)
     * HTTP Method: PUT
     * URL: http://localhost:8080/api/destinations/{id}/rate
     * Request Body: {"rating": 4.5}
     * 
     * @param id - Destination ID to rate
     * @param ratingRequest - Map containing rating value
     * @return Response message with HTTP 200 status
     */
    @PutMapping("/{id}/rate")
    // Maps PUT requests to /api/destinations/{id}/rate
    public ResponseEntity<Map<String, String>> rateDestination(
        @PathVariable Long id,
        @RequestBody Map<String, Double> ratingRequest
        // Accept a map with "rating" key and Double value
    ) {
        // Extract rating from request map
        Double rating = ratingRequest.get("rating");
        // get(): retrieve value by key from map
        
        // Validate rating is in acceptable range (1-5)
        if (rating != null && rating >= 0 && rating <= 5) {
            // Call service to update the rating
            destinationService.updateDestinationRating(id, rating);
            
            // Create success response
            Map<String, String> response = new HashMap<>();
            response.put("message", "Destination rated successfully with rating: " + rating);
            
            return ResponseEntity.ok(response);
        } else {
            // Create error response if rating is invalid
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Rating must be between 0 and 5");
            
            // Return HTTP 400 BAD REQUEST for invalid input
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                // BAD_REQUEST: 400 status code (client sent malformed request)
                .body(errorResponse);
        }
    }
    
    /**
     * ENDPOINT: Get statistics (MORE MENU - Statistics/Dashboard)
     * HTTP Method: GET
     * URL: http://localhost:8080/api/destinations/stats/total
     * 
     * @return Map containing statistics like total destination count
     */
    @GetMapping("/stats/total")
    // Maps GET requests to /api/destinations/stats/total
    public ResponseEntity<Map<String, Object>> getStatistics() {
        // Create a map to hold statistics
        Map<String, Object> stats = new HashMap<>();
        // Object: allows storing different data types (Long, String, etc.)
        
        // Get total count of destinations
        Long totalDestinations = destinationService.getTotalDestinations();
        stats.put("totalDestinations", totalDestinations);
        
        // Return statistics with HTTP 200 OK
        return ResponseEntity.ok(stats);
    }
}
