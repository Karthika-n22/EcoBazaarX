package com.project.ecobazaarx.repository;

import com.project.ecobazaarx.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Existing methods
    List<Product> findBySellerId(Long sellerId);
    List<Product> findByApproved(Boolean approved);
    List<Product> findByEcoCertified(Boolean ecoCertified);
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByApprovedTrue();
    
    // New methods for Milestone 2
    
    // Find by eco rating
    List<Product> findByEcoRatingAndApprovedTrue(String ecoRating);
    
    // Find eco-friendly products (A or B rating)
    @Query("SELECT p FROM Product p WHERE p.approved = true AND p.ecoRating IN ('A', 'B') ORDER BY p.carbonImpact ASC")
    List<Product> findEcoFriendlyProducts();
    
    // Search by name, category or price range
    @Query("SELECT p FROM Product p WHERE p.approved = true AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.category) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.details) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Product> searchProducts(@Param("query") String query);
    
    // Filter by price range
    @Query("SELECT p FROM Product p WHERE p.approved = true AND p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);
    
    // Filter by carbon impact range
    @Query("SELECT p FROM Product p WHERE p.approved = true AND p.carbonImpact BETWEEN :minCarbon AND :maxCarbon")
    List<Product> findByCarbonRange(@Param("minCarbon") Double minCarbon, @Param("maxCarbon") Double maxCarbon);
    
    // Sort by lowest carbon footprint
    @Query("SELECT p FROM Product p WHERE p.approved = true ORDER BY p.carbonImpact ASC")
    List<Product> findAllOrderByCarbonImpactAsc();
    
    // Sort by highest eco rating (A first, then B, C, D)
    @Query("SELECT p FROM Product p WHERE p.approved = true ORDER BY p.ecoRating ASC, p.carbonImpact ASC")
    List<Product> findAllOrderByEcoRatingAsc();
    
    // Advanced search with multiple filters
    @Query("SELECT p FROM Product p WHERE p.approved = true AND " +
           "(:category IS NULL OR p.category = :category) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:ecoRating IS NULL OR p.ecoRating = :ecoRating) AND " +
           "(:ecoCertified IS NULL OR p.ecoCertified = :ecoCertified)")
    List<Product> findWithFilters(
        @Param("category") String category,
        @Param("minPrice") Double minPrice,
        @Param("maxPrice") Double maxPrice,
        @Param("ecoRating") String ecoRating,
        @Param("ecoCertified") Boolean ecoCertified
    );
    
    // Find products pending approval
    List<Product> findByApprovedFalse();
    
    // Find by category and eco-certified
    List<Product> findByCategoryAndEcoCertifiedAndApprovedTrue(String category, Boolean ecoCertified);
}
