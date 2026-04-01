-- MySQL Database Schema for Travel Destination Management System
-- This script creates the database and tables required for the application

-- Create the database (if using MySQL Workbench, create this manually first)
-- Command: CREATE DATABASE IF NOT EXISTS travel_db;

-- Select the database to use
USE travel_db;

-- ============================================================================
-- Table: destinations
-- Purpose: Stores information about travel destinations
-- ============================================================================
CREATE TABLE IF NOT EXISTS destinations (
    -- Primary Key: Unique identifier for each destination
    -- INT AUTO_INCREMENT: automatically generates unique increasing ID
    id BIGINT NOT NULL AUTO_INCREMENT,
    
    -- Destination name (e.g., "Eiffel Tower", "Taj Mahal")
    -- VARCHAR(100): string with maximum 100 characters
    -- NOT NULL: this field must always have a value
    name VARCHAR(100) NOT NULL,
    
    -- Country/region where destination is located
    -- VARCHAR(100): country names typically fit in 100 characters
    country VARCHAR(100) NOT NULL,
    
    -- Detailed description of the destination
    -- TEXT: allows up to 65,535 characters for longer descriptions
    description TEXT,
    
    -- Estimated daily cost per person in USD
    -- DECIMAL(10,2): can store numbers up to 99,999,999.99 with 2 decimal places
    -- NULL allowed: cost information may not always be available
    estimated_cost DECIMAL(10, 2),
    
    -- Best season/time to visit (e.g., "March to May", "December to February")
    -- VARCHAR(100): season descriptions are relatively short
    best_season VARCHAR(100),
    
    -- List of main attractions and activities
    -- TEXT: allows storing lengthy lists or JSON
    attractions TEXT,
    
    -- User rating on scale 1-5
    -- DECIMAL(3,2): can store values like 4.75, 3.25, etc.
    -- Allows one integer + two decimal places
    rating DECIMAL(3, 2),
    
    -- Count of visitors who have visited this destination
    -- INT: integer value, suitable for visitor counts
    visitor_count INT,
    
    -- Flag indicating if destination is popular/featured
    -- BOOLEAN: True/False (stored as 1/0 in MySQL)
    -- DEFAULT FALSE: defaults to 0 if not specified
    is_popular BOOLEAN DEFAULT FALSE,
    
    -- Timestamp when record was created
    -- BIGINT: stores milliseconds since epoch (Unix timestamp)
    -- For database-level timestamp generation:
    -- created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at BIGINT,
    
    -- Timestamp when record was last updated
    -- BIGINT: milliseconds since epoch
    -- For database-level auto-update:
    -- updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_at BIGINT,
    
    -- PRIMARY KEY: uniquely identifies each record
    -- Allows fast lookups by ID
    PRIMARY KEY (id),
    
    -- INDEX on country: speeds up queries filtering by country
    -- Without index, MySQL needs to scan all rows (slow on large tables)
    INDEX idx_country (country),
    
    -- INDEX on is_popular: speeds up queries for popular destinations
    INDEX idx_is_popular (is_popular),
    
    -- INDEX on rating: allows efficient sorting by rating
    INDEX idx_rating (rating),
    
    -- UNIQUE INDEX on name: each destination name must be unique
    -- Prevents duplicate destinations with same name
    UNIQUE INDEX unique_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
-- ENGINE=InnoDB: provides ACID transactions, Foreign Keys, etc.
-- CHARSET=utf8mb4: supports all Unicode characters (emoji, special chars)
-- COLLATE=utf8mb4_unicode_ci: case-insensitive comparison for text

-- ============================================================================
-- Optional: Sample Data for Testing
-- ============================================================================

-- Insert sample destinations for testing the application
INSERT INTO destinations (name, country, description, estimated_cost, best_season, attractions, rating, visitor_count, is_popular, created_at, updated_at)
VALUES
-- Eiffel Tower in France
('Eiffel Tower', 'France', 
'The iconic iron lattice tower in Paris, built for the 1889 World Fair. Symbol of Paris and France.', 
25.00, 'April to June', 
'Tower climbing, scenic views, nearby museums, riverside walks', 
4.8, 7000000, TRUE, 1700000000000, 1700000000000),

-- Taj Mahal in India
('Taj Mahal', 'India', 
'UNESCO World Heritage site and mausoleum built by Mughal Emperor Shah Jahan. Symbol of love and architecture.', 
5.00, 'October to March', 
'Monument viewing, photography, nearby gardens, cultural tours', 
4.9, 8000000, TRUE, 1700000000000, 1700000000000),

-- Great Wall of China
('Great Wall of China', 'China', 
'Ancient defensive structure spanning thousands of kilometers. One of the most impressive engineering feats.', 
15.00, 'September to October', 
'Wall trekking, hiking, historical tours, photography',
4.7, 10000000, TRUE, 1700000000000, 1700000000000),

-- Statue of Liberty
('Statue of Liberty', 'United States', 
'Iconic monument in New York Harbor symbolizing freedom and democracy. UNESCO World Heritage site.',
25.00, 'May to September',
'Monument tours, ferry rides, museum visits, Liberty Island hopping',
4.6, 4000000, TRUE, 1700000000000, 1700000000000),

-- Christ the Redeemer
('Christ the Redeemer', 'Brazil',
'Monumental Christ statue overlooking Rio de Janeiro. One of the New Seven Wonders of the World.',
20.00, 'May to August',
'Statue visits, panoramic views, cable car rides, sunset viewing',
4.8, 5000000, TRUE, 1700000000000, 1700000000000);

-- ============================================================================
-- Verification Queries
-- ============================================================================
-- Run these to verify data is correctly inserted:

-- Count total destinations
-- SELECT COUNT(*) as total_destinations FROM destinations;

-- View all destinations
-- SELECT * FROM destinations;

-- Find destinations in France
-- SELECT * FROM destinations WHERE country = 'France';

-- Find popular destinations
-- SELECT * FROM destinations WHERE is_popular = TRUE;

-- Find highly-rated destinations
-- SELECT * FROM destinations WHERE rating >= 4.7;

-- Find destinations by visitor count (most visited first)
-- SELECT name, country, visitor_count FROM destinations ORDER BY visitor_count DESC;
