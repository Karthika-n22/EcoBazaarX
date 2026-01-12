package com.project.ecobazaarx.repository;

import com.project.ecobazaarx.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findBySellerId(Long sellerId);
    List<Product> findByApproved(Boolean approved);
    List<Product> findByEcoCertified(Boolean ecoCertified);
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByApprovedTrue();
}
