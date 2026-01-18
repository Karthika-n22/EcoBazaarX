package com.project.ecobazaarx.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(length = 2000)
    private String details;
    
    @Column(name = "seller_id", nullable = false)
    private Long sellerId;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(name = "carbon_impact", nullable = false)
    private Double carbonImpact; // CO2e in kg
    
    @Column(name = "eco_certified")
    private Boolean ecoCertified = false;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(name = "category")
    private String category;
    
    @Column(name = "stock")
    private Integer stock = 0;
    
    @Column(name = "eco_rating")
    private String ecoRating; // A, B, C, D rating
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "approved")
    private Boolean approved = false;
}
