package com.example.repository;

// Import Spring Data JPA Repository interface
import org.springframework.data.jpa.repository.JpaRepository;
// Import custom Query annotation for writing JPQL/SQL queries
import org.springframework.data.jpa.repository.Query;
// Import request parameter annotation
import org.springframework.data.repository.query.Param;
// Import stereotype for marking this as a repository
import org.springframework.stereotype.Repository;
// Import Collections for return types
import java.util.List;
import java.util.Optional;

// Import the Destination entity
import com.example.entity.Destination;

/**
 * DestinationRepository Interface
 * 
 * Extends JpaRepository to provide CRUD operations for Destination entity
 * JpaRepository<Entity, PrimaryKeyType> provides:
 * - save(), saveAll() - CREATE/UPDATE operations
 * - findById(), findAll() - READ operations
 * - delete(), deleteById(), deleteAll() - DELETE operations
 * - update operations through save()
 * 
 * Also allows writing custom queries using @Query annotation
 */
@Repository
// Spring annotation marking this as a data access object (DAO) component
public interface DestinationRepository extends JpaRepository<Destination, Long> {
    
    /**
     * Custom method to find destinations by country
     * Method naming convention: findBy<FieldName>
     * Spring Data automatically generates SQL from method name
     * 
     * @param country - The country to search for
     * @return List of destinations in that country
     */
    List<Destination> findByCountry(String country);
    
    /**
     * Custom method to find destinations by name (case-insensitive)
     * IgnoreCase modifier makes SQL case-insensitive comparison
     * 
     * @param name - The destination name to search for
     * @return List of destinations matching the name
     */
    List<Destination> findByNameIgnoreCase(String name);
    
    /**
     * Custom method to find destinations that contain a keyword in name or description
     * Uses custom @Query with LIKE operator for partial matching
     * 
     * @param keyword - Search term to find in name or description
     * @return List of matching destinations
     */
    @Query("SELECT d FROM Destination d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(d.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    // JPQL Query: 
    // - FROM Destination d: reads from Destination entity
    // - WHERE condition: filters destinations
    // - LOWER(): converts text to lowercase for case-insensitive matching
    // - CONCAT('%', :keyword, '%'): wraps keyword with wildcards for LIKE operator
    // - :keyword: named parameter passed from method argument
    List<Destination> searchByKeyword(@Param("keyword") String keyword);
    // @Param annotation maps method parameter to JPQL parameter
    
    /**
     * Custom method to find all popular destinations
     * Popular destination flag is useful for homepage/featured sections
     * 
     * @return List of destinations marked as popular
     */
    List<Destination> findByIsPopularTrue();
    // Method name convention: findBy<FieldName>True/False
    
    /**
     * Custom method to find destinations with rating greater than specified value
     * Useful for showing highly-rated destinations
     * 
     * @param rating - Minimum rating threshold
     * @return List of destinations with rating >= provided value
     */
    List<Destination> findByRatingGreaterThanEqual(Double rating);
    // Supports comparison operators like GreaterThan, LessThan, Between, etc.
    
    /**
     * Custom method to find destinations sorted by visitor count (descending)
     * Retrieves top destinations by popularity/visitor count
     * 
     * @return List of all destinations sorted by visitor count in descending order
     */
    @Query("SELECT d FROM Destination d ORDER BY d.visitorCount DESC")
    // Custom JPQL query with ORDER BY clause
    // DESC: descending order (highest visitor count first)
    List<Destination> findTopDestinationsByVisitors();
    
    /**
     * Find destinations by country with specific rating threshold
     * Combines multiple filter conditions
     * 
     * @param country - Filter by country
     * @param rating - Minimum rating requirement
     * @return List of high-rated destinations in a country
     */
    List<Destination> findByCountryAndRatingGreaterThanEqual(String country, Double rating);
    // Method name can combine multiple conditions with "And" operator
    
    /**
     * Custom paginated search query
     * Returns limited number of destinations ordered by creation date
     * Used for homepage/recent additions section
     * 
     * @return List of most recent destinations (up to database/repository limit)
     */
    @Query("SELECT d FROM Destination d ORDER BY d.createdAt DESC LIMIT 10")
    // LIMIT 10: restricts results to 10 records
    // ORDER BY d.createdAt DESC: newest records first
    List<Destination> findRecentDestinations();
}
