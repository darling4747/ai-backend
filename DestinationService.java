package com.example.service;

// Import required classes
import com.example.dto.DestinationDTO;
// DTO for transferring data between layers
import com.example.entity.Destination;
// JPA entity class for database mapping
import com.example.repository.DestinationRepository;
// Repository for database access
import lombok.RequiredArgsConstructor;
// Lombok: generates constructor with required fields for dependency injection
import org.springframework.stereotype.Service;
// Spring annotation marking this as a service/business logic component
import java.util.List;
// For List collections
import java.util.Optional;
// For handling optional values
import java.util.stream.Collectors;
// For Stream API operations

/**
 * DestinationService
 * 
 * Service layer class containing business logic for destination management
 * Services handle:
 * - Complex business operations
 * - Data transformation between DTOs and entities
 * - Database transaction management
 * - Validation and business rule enforcement
 * - Separation of concerns from controller layer
 */
@Service
// Spring annotation marking this class as a service component (singleton)
@RequiredArgsConstructor
// Lombok: generates constructor with all final fields (dependency injection)
public class DestinationService {
    
    /**
     * Repository dependency for database access
     * Spring automatically injects this via constructor
     */
    private final DestinationRepository destinationRepository;
    // "final" keyword with Lombok's @RequiredArgsConstructor enables constructor injection
    
    /**
     * CREATE Operation: Add a new destination
     * 
     * @param destinationDTO - Data transfer object with destination details
     * @return Created destination with auto-generated ID
     */
    public DestinationDTO createDestination(DestinationDTO destinationDTO) {
        // Create a new Destination entity from DTO data
        Destination destination = new Destination();
        // Set all fields from DTO to entity (manual mapping)
        destination.setName(destinationDTO.getName());
        destination.setCountry(destinationDTO.getCountry());
        destination.setDescription(destinationDTO.getDescription());
        destination.setEstimatedCost(destinationDTO.getEstimatedCost());
        destination.setBestSeason(destinationDTO.getBestSeason());
        destination.setAttractions(destinationDTO.getAttractions());
        destination.setRating(destinationDTO.getRating());
        destination.setVisitorCount(destinationDTO.getVisitorCount() != null ? destinationDTO.getVisitorCount() : 0);
        // Default visitor count to 0 if not provided
        destination.setIsPopular(destinationDTO.getIsPopular() != null ? destinationDTO.getIsPopular() : false);
        // Default isPopular to false if not provided
        
        // Save the entity to database
        Destination savedDestination = destinationRepository.save(destination);
        // save() method returns the saved entity with generated ID
        
        // Convert the saved entity back to DTO and return
        return convertToDTO(savedDestination);
        // Method returns DTO instead of entity to maintain API contract
    }
    
    /**
     * READ Operation: Get all destinations
     * 
     * @return List of all destinations as DTOs
     */
    public List<DestinationDTO> getAllDestinations() {
        // Fetch all destinations from database
        List<Destination> destinations = destinationRepository.findAll();
        // findAll() is a built-in JpaRepository method returning all records
        
        // Transform each Destination entity to DestinationDTO
        return destinations.stream()
            // Convert List to Stream for functional processing
            .map(this::convertToDTO)
            // map(): applies convertToDTO method to each element
            .collect(Collectors.toList());
            // collect(): transforms Stream back to List
    }
    
    /**
     * READ Operation: Get a single destination by ID
     * 
     * @param id - The destination ID to retrieve
     * @return The destination if found, null otherwise (in real app, throw exception)
     */
    public DestinationDTO getDestinationById(Long id) {
        // Query database for destination with given ID
        Optional<Destination> destination = destinationRepository.findById(id);
        // Optional<T>: wrapper that may or may not contain a value
        
        // If destination exists, convert to DTO and return; otherwise return null
        return destination.map(this::convertToDTO).orElse(null);
        // map(): applies function only if Optional contains value
        // orElse(null): returns null if Optional is empty
    }
    
    /**
     * UPDATE Operation: Modify an existing destination
     * 
     * @param id - ID of destination to update
     * @param destinationDTO - New data for the destination
     * @return Updated destination details
     */
    public DestinationDTO updateDestination(Long id, DestinationDTO destinationDTO) {
        // Find the existing destination by ID
        Optional<Destination> existingDestination = destinationRepository.findById(id);
        // Optional result since record may not exist
        
        // Check if destination exists before updating
        if (existingDestination.isPresent()) {
            // Get the actual destination object from Optional
            Destination destination = existingDestination.get();
            // get(): unwraps the value from Optional
            
            // Update all fields with new values from DTO
            destination.setName(destinationDTO.getName());
            destination.setCountry(destinationDTO.getCountry());
            destination.setDescription(destinationDTO.getDescription());
            destination.setEstimatedCost(destinationDTO.getEstimatedCost());
            destination.setBestSeason(destinationDTO.getBestSeason());
            destination.setAttractions(destinationDTO.getAttractions());
            destination.setRating(destinationDTO.getRating());
            destination.setVisitorCount(destinationDTO.getVisitorCount());
            destination.setIsPopular(destinationDTO.getIsPopular());
            // All field assignments update the entity object
            
            // Save the modified entity (JPA detects changes and updates database)
            Destination updatedDestination = destinationRepository.save(destination);
            // save() performs UPDATE instead of INSERT since entity has ID
            
            // Convert and return the updated destination
            return convertToDTO(updatedDestination);
        }
        
        // Return null if destination not found (should throw exception in production)
        return null;
    }
    
    /**
     * DELETE Operation: Remove a destination
     * 
     * @param id - ID of destination to delete
     * @return true if deletion was successful, false if not found
     */
    public boolean deleteDestination(Long id) {
        // Check if destination exists before attempting deletion
        if (destinationRepository.existsById(id)) {
            // existsById() returns boolean: true if record exists
            
            // Delete the destination by its ID
            destinationRepository.deleteById(id);
            // deleteById() performs DELETE WHERE id = ?
            
            return true;
            // Indicate successful deletion
        }
        // Return false if destination didn't exist
        return false;
    }
    
    /**
     * SEARCH Operation: Find destinations by country
     * Filters all destinations to those in a specific country
     * 
     * @param country - Country name to filter by
     * @return List of destinations in that country
     */
    public List<DestinationDTO> getDestinationsByCountry(String country) {
        // Query repository for destinations matching country
        List<Destination> destinations = destinationRepository.findByCountry(country);
        // findByCountry(): custom query method (defined in repository)
        
        // Transform all matching destinations to DTOs
        return destinations.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * SEARCH Operation: Search destinations by keyword
     * Searches in destination name and description
     * 
     * @param keyword - Search term to look for
     * @return List of matching destinations
     */
    public List<DestinationDTO> searchDestinations(String keyword) {
        // Query repository using full-text style search
        List<Destination> destinations = destinationRepository.searchByKeyword(keyword);
        // searchByKeyword(): custom query using LIKE operator
        
        // Transform results to DTOs
        return destinations.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * FILTER Operation: Get top-rated destinations
     * Returns destinations with rating greater than threshold
     * 
     * @param rating - Minimum rating filter
     * @return List of highly-rated destinations
     */
    public List<DestinationDTO> getTopRatedDestinations(Double rating) {
        // Query for destinations with rating >= specified value
        List<Destination> destinations = destinationRepository.findByRatingGreaterThanEqual(rating);
        // Method name convention: findBy<Field>GreaterThanEqual
        
        // Transform and return as DTOs
        return destinations.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * FILTER Operation: Get popular destinations
     * Returns destinations marked as popular for featured display
     * 
     * @return List of popular destinations
     */
    public List<DestinationDTO> getPopularDestinations() {
        // Query for all destinations with isPopular = true
        List<Destination> destinations = destinationRepository.findByIsPopularTrue();
        // findByIsPopularTrue(): queries WHERE is_popular = true
        
        // Transform and return as DTOs
        return destinations.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * SORT Operation: Get destinations sorted by visitor count
     * Returns most visited destinations first
     * 
     * @return List of destinations sorted by popularity
     */
    public List<DestinationDTO> getDestinationsByPopularity() {
        // Query for destinations ordered by visitor count (descending)
        List<Destination> destinations = destinationRepository.findTopDestinationsByVisitors();
        // Custom query with ORDER BY clause
        
        // Transform and return as DTOs
        return destinations.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * UPDATE Operation: Increment visitor count
     * Called when a user views or visits a destination
     * 
     * @param id - Destination ID to increment for
     */
    public void incrementVisitorCount(Long id) {
        // Find the destination by ID
        Optional<Destination> destination = destinationRepository.findById(id);
        
        // If found, increment its visitor count
        if (destination.isPresent()) {
            Destination dest = destination.get();
            // Get current visitor count (handle null case)
            Integer currentCount = dest.getVisitorCount() != null ? dest.getVisitorCount() : 0;
            // Increment by 1
            dest.setVisitorCount(currentCount + 1);
            // Save the updated count
            destinationRepository.save(dest);
        }
    }
    
    /**
     * UPDATE Operation: Update destination rating
     * Called when a user/reviewer rates a destination
     * 
     * @param id - Destination ID
     * @param newRating - New rating value (1-5)
     */
    public void updateDestinationRating(Long id, Double newRating) {
        // Find the destination by ID
        Optional<Destination> destination = destinationRepository.findById(id);
        
        // If found, update the rating
        if (destination.isPresent()) {
            Destination dest = destination.get();
            // Set the new rating value
            dest.setRating(newRating);
            // Save the updated rating
            destinationRepository.save(dest);
        }
    }
    
    /**
     * UTILITY Method: Convert Destination entity to DestinationDTO
     * Handles the transformation between database entity and API response object
     * 
     * @param destination - Entity object to convert
     * @return DTO object suitable for API responses
     */
    private DestinationDTO convertToDTO(Destination destination) {
        // Create a new DTO instance
        DestinationDTO dto = new DestinationDTO();
        // Manually map each field from entity to DTO
        dto.setId(destination.getId());
        dto.setName(destination.getName());
        dto.setCountry(destination.getCountry());
        dto.setDescription(destination.getDescription());
        dto.setEstimatedCost(destination.getEstimatedCost());
        dto.setBestSeason(destination.getBestSeason());
        dto.setAttractions(destination.getAttractions());
        dto.setRating(destination.getRating());
        dto.setVisitorCount(destination.getVisitorCount());
        dto.setIsPopular(destination.getIsPopular());
        dto.setCreatedAt(destination.getCreatedAt());
        dto.setUpdatedAt(destination.getUpdatedAt());
        
        // Return the populated DTO
        return dto;
    }
    
    /**
     * GET STATISTICS: Get total number of destinations
     * Used for analytics and dashboard
     * 
     * @return Count of all destinations in database
     */
    public Long getTotalDestinations() {
        // count() is a built-in JpaRepository method
        return destinationRepository.count();
    }
}
