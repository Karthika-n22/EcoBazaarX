package com.project.ecobazaarx.service;

import com.project.ecobazaarx.model.Product;
import com.project.ecobazaarx.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CarbonCalculationService carbonCalculationService;
    
    // ========== Basic CRUD Operations ==========
    
    public List<Product> getAllProducts() {
        return productRepository.findByApprovedTrue();
    }
    
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
    
    public List<Product> getProductsBySeller(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }
    
    public Product createProduct(Product product) {
        // Set initial values
        product.setApproved(false);
        product.setCreatedAt(LocalDateTime.now());
        
        // Calculate and assign eco-rating
        carbonCalculationService.assignEcoRating(product);
        
        return productRepository.save(product);
    }
    
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        
        // Update fields
        product.setName(productDetails.getName());
        product.setDetails(productDetails.getDetails());
        product.setPrice(productDetails.getPrice());
        product.setCarbonImpact(productDetails.getCarbonImpact());
        product.setCategory(productDetails.getCategory());
        product.setStock(productDetails.getStock());
        product.setImageUrl(productDetails.getImageUrl());
        
        if (productDetails.getEcoCertified() != null) {
            product.setEcoCertified(productDetails.getEcoCertified());
        }
        
        // Recalculate eco-rating
        carbonCalculationService.assignEcoRating(product);
        
        return productRepository.save(product);
    }
    
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
    
    // ========== Admin Operations ==========
    
    public Product approveProduct(Long id) {
        Product product = getProductById(id);
        product.setApproved(true);
        return productRepository.save(product);
    }
    
    public Product certifyProduct(Long id) {
        Product product = getProductById(id);
        product.setEcoCertified(true);
        return productRepository.save(product);
    }
    
    public List<Product> getPendingProducts() {
        return productRepository.findByApprovedFalse();
    }
    
    // ========== Search & Filter Operations ==========
    
    public List<Product> searchProducts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllProducts();
        }
        return productRepository.searchProducts(query.trim());
    }
    
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> getEcoFriendlyProducts() {
        return productRepository.findEcoFriendlyProducts();
    }
    
    public List<Product> getProductsByEcoRating(String ecoRating) {
        return productRepository.findByEcoRatingAndApprovedTrue(ecoRating);
    }
    
    public List<Product> getEcoCertifiedProducts() {
        return productRepository.findByEcoCertified(true);
    }
    
    public List<Product> filterByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceRange(minPrice, maxPrice);
    }
    
    public List<Product> filterByCarbonRange(Double minCarbon, Double maxCarbon) {
        return productRepository.findByCarbonRange(minCarbon, maxCarbon);
    }
    
    // ========== Advanced Filtering ==========
    
    public List<Product> filterProducts(String category, Double minPrice, Double maxPrice, 
                                       String ecoRating, Boolean ecoCertified) {
        return productRepository.findWithFilters(category, minPrice, maxPrice, ecoRating, ecoCertified);
    }
    
    // ========== Sorting Operations ==========
    
    public List<Product> sortByLowestCarbonFootprint() {
        return productRepository.findAllOrderByCarbonImpactAsc();
    }
    
    public List<Product> sortByHighestEcoRating() {
        return productRepository.findAllOrderByEcoRatingAsc();
    }
    
    public List<Product> sortByPrice(boolean ascending) {
        List<Product> products = getAllProducts();
        return products.stream()
                .sorted(ascending ? 
                    Comparator.comparing(Product::getPrice) : 
                    Comparator.comparing(Product::getPrice).reversed())
                .collect(Collectors.toList());
    }
    
    public List<Product> sortByName(boolean ascending) {
        List<Product> products = getAllProducts();
        return products.stream()
                .sorted(ascending ? 
                    Comparator.comparing(Product::getName) : 
                    Comparator.comparing(Product::getName).reversed())
                .collect(Collectors.toList());
    }
    
    // ========== Combined Search, Filter & Sort ==========
    
    public List<Product> searchFilterAndSort(String searchQuery, String category, 
                                             Double minPrice, Double maxPrice,
                                             String ecoRating, Boolean ecoCertified,
                                             String sortBy, boolean ascending) {
        List<Product> products;
        
        // First apply search and filters
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            products = searchProducts(searchQuery);
            
            // Apply additional filters on search results
            if (category != null) {
                String finalCategory = category;
                products = products.stream()
                        .filter(p -> finalCategory.equals(p.getCategory()))
                        .collect(Collectors.toList());
            }
            if (minPrice != null) {
                products = products.stream()
                        .filter(p -> p.getPrice() >= minPrice)
                        .collect(Collectors.toList());
            }
            if (maxPrice != null) {
                products = products.stream()
                        .filter(p -> p.getPrice() <= maxPrice)
                        .collect(Collectors.toList());
            }
            if (ecoRating != null) {
                products = products.stream()
                        .filter(p -> ecoRating.equals(p.getEcoRating()))
                        .collect(Collectors.toList());
            }
            if (ecoCertified != null) {
                products = products.stream()
                        .filter(p -> ecoCertified.equals(p.getEcoCertified()))
                        .collect(Collectors.toList());
            }
        } else {
            // Use filter query if no search term
            products = filterProducts(category, minPrice, maxPrice, ecoRating, ecoCertified);
        }
        
        // Apply sorting
        if (sortBy != null) {
            switch (sortBy.toLowerCase()) {
                case "carbon":
                    products = products.stream()
                            .sorted(ascending ? 
                                Comparator.comparing(Product::getCarbonImpact) : 
                                Comparator.comparing(Product::getCarbonImpact).reversed())
                            .collect(Collectors.toList());
                    break;
                case "price":
                    products = products.stream()
                            .sorted(ascending ? 
                                Comparator.comparing(Product::getPrice) : 
                                Comparator.comparing(Product::getPrice).reversed())
                            .collect(Collectors.toList());
                    break;
                case "name":
                    products = products.stream()
                            .sorted(ascending ? 
                                Comparator.comparing(Product::getName) : 
                                Comparator.comparing(Product::getName).reversed())
                            .collect(Collectors.toList());
                    break;
                case "ecorating":
                    products = products.stream()
                            .sorted(ascending ? 
                                Comparator.comparing(Product::getEcoRating) : 
                                Comparator.comparing(Product::getEcoRating).reversed())
                            .collect(Collectors.toList());
                    break;
            }
        }
        
        return products;
    }
    
    // ========== Utility Methods ==========
    
    public String getProductEcoRatingDescription(Long id) {
        Product product = getProductById(id);
        return carbonCalculationService.getEcoRatingDescription(product.getEcoRating());
    }
    
    public String formatProductCarbonImpact(Long id) {
        Product product = getProductById(id);
        return carbonCalculationService.formatCarbonImpact(product.getCarbonImpact());
    }
}
