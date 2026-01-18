package com.project.ecobazaarx.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "carbon_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarbonReport {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Column(nullable = false)
    private String month; // Format: YYYY-MM
    
    @Column(name = "carbon_saved")
    private Double carbonSaved = 0.0;
    
    @Column(name = "eco_rank")
    private Integer ecoRank;
    
    @Column(name = "total_spent")
    private Double totalSpent = 0.0;
    
    @Column(name = "eco_purchases")
    private Integer ecoPurchases = 0;
}
