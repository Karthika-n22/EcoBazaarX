package com.project.ecobazaarx.service;

import com.project.ecobazaarx.model.Product;
import org.springframework.stereotype.Service;

/**
 * Service for calculating carbon footprint and eco-ratings
 * Based on carbon impact thresholds
 */
@Service
public class CarbonCalculationService {
    
    // Eco-rating thresholds (CO2e in kg)
    private static final double EXCELLENT_THRESHOLD = 1.0;  // A rating
    private static final double GOOD_THRESHOLD = 3.0;       // B rating
    private static final double FAIR_THRESHOLD = 5.0;       // C rating
    // Above 5.0 is D rating
    
    /**
     * Calculate and assign eco-rating based on carbon impact
     * @param product The product to calculate rating for
     * @return The calculated eco-rating (A, B, C, or D)
     */
    public String calculateEcoRating(Product product) {
        if (product == null || product.getCarbonImpact() == null) {
            return "D";
        }
        
        double carbon = product.getCarbonImpact();
        
        if (carbon < EXCELLENT_THRESHOLD) {
            return "A"; // Excellent - Very low carbon footprint
        } else if (carbon < GOOD_THRESHOLD) {
            return "B"; // Good - Low carbon footprint
        } else if (carbon < FAIR_THRESHOLD) {
            return "C"; // Fair - Moderate carbon footprint
        } else {
            return "D"; // Poor - High carbon footprint
        }
    }
    
    /**
     * Calculate and assign eco-rating, then update the product
     * @param product The product to update with calculated rating
     */
    public void assignEcoRating(Product product) {
        String rating = calculateEcoRating(product);
        product.setEcoRating(rating);
    }
    
    /**
     * Check if a product qualifies as eco-friendly
     * @param product The product to check
     * @return true if product has A or B rating
     */
    public boolean isEcoFriendly(Product product) {
        String rating = product.getEcoRating();
        return "A".equals(rating) || "B".equals(rating);
    }
    
    /**
     * Calculate total carbon impact for multiple products
     * @param products Array of products with their quantities
     * @return Total carbon impact in kg CO2e
     */
    public double calculateTotalCarbonImpact(Product[] products, int[] quantities) {
        if (products == null || quantities == null || products.length != quantities.length) {
            return 0.0;
        }
        
        double total = 0.0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getCarbonImpact() != null) {
                total += products[i].getCarbonImpact() * quantities[i];
            }
        }
        return total;
    }
    
    /**
     * Get eco-rating description
     * @param rating The eco-rating (A, B, C, or D)
     * @return Human-readable description
     */
    public String getEcoRatingDescription(String rating) {
        if (rating == null) return "Unknown";
        
        return switch (rating) {
            case "A" -> "Excellent - Very low carbon footprint (< 1.0 kg CO₂e)";
            case "B" -> "Good - Low carbon footprint (1.0-3.0 kg CO₂e)";
            case "C" -> "Fair - Moderate carbon footprint (3.0-5.0 kg CO₂e)";
            case "D" -> "Poor - High carbon footprint (> 5.0 kg CO₂e)";
            default -> "Unknown";
        };
    }
    
    /**
     * Calculate carbon savings by comparing with average product
     * @param product The eco-friendly product
     * @param averageCarbonImpact Average carbon impact for the category
     * @return Carbon savings in kg CO2e
     */
    public double calculateCarbonSavings(Product product, double averageCarbonImpact) {
        if (product == null || product.getCarbonImpact() == null) {
            return 0.0;
        }
        
        double savings = averageCarbonImpact - product.getCarbonImpact();
        return Math.max(0.0, savings); // Return 0 if no savings
    }
    
    /**
     * Format carbon impact for display
     * @param carbonImpact Carbon impact in kg
     * @return Formatted string
     */
    public String formatCarbonImpact(double carbonImpact) {
        return String.format("%.2f kg CO₂e", carbonImpact);
    }
}
