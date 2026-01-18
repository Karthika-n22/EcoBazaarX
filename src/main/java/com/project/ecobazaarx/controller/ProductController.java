package com.project.ecobazaarx.controller;

import com.project.ecobazaarx.model.Product;
import com.project.ecobazaarx.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    // ========== Basic Product Operations ==========
    
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public ResponseEntity<Map<String, String>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Product deleted successfully");
        return ResponseEntity.ok(response);
    }
    
    // ========== Search Operations ==========
    
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String ecoRating,
            @RequestParam(required = false) Boolean ecoCertified,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false, defaultValue = "true") boolean ascending
    ) {
        List<Product> products = productService.searchFilterAndSort(
            query, category, minPrice, maxPrice, ecoRating, ecoCertified, sortBy, ascending
        );
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/search/simple")
    public ResponseEntity<List<Product>> simpleSearch(@RequestParam String query) {
        return ResponseEntity.ok(productService.searchProducts(query));
    }
    
    // ========== Filter Operations ==========
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }
    
    @GetMapping("/eco-friendly")
    public ResponseEntity<List<Product>> getEcoFriendlyProducts() {
        return ResponseEntity.ok(productService.getEcoFriendlyProducts());
    }
    
    @GetMapping("/eco-rating/{rating}")
    public ResponseEntity<List<Product>> getProductsByEcoRating(@PathVariable String rating) {
        return ResponseEntity.ok(productService.getProductsByEcoRating(rating));
    }
    
    @GetMapping("/eco-certified")
    public ResponseEntity<List<Product>> getEcoCertifiedProducts() {
        return ResponseEntity.ok(productService.getEcoCertifiedProducts());
    }
    
    @GetMapping("/filter/price")
    public ResponseEntity<List<Product>> filterByPrice(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice
    ) {
        return ResponseEntity.ok(productService.filterByPriceRange(minPrice, maxPrice));
    }
    
    @GetMapping("/filter/carbon")
    public ResponseEntity<List<Product>> filterByCarbon(
            @RequestParam Double minCarbon,
            @RequestParam Double maxCarbon
    ) {
        return ResponseEntity.ok(productService.filterByCarbonRange(minCarbon, maxCarbon));
    }
    
    // ========== Sort Operations ==========
    
    @GetMapping("/sort/carbon")
    public ResponseEntity<List<Product>> sortByLowestCarbon() {
        return ResponseEntity.ok(productService.sortByLowestCarbonFootprint());
    }
    
    @GetMapping("/sort/eco-rating")
    public ResponseEntity<List<Product>> sortByEcoRating() {
        return ResponseEntity.ok(productService.sortByHighestEcoRating());
    }
    
    @GetMapping("/sort/price")
    public ResponseEntity<List<Product>> sortByPrice(
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        return ResponseEntity.ok(productService.sortByPrice(ascending));
    }
    
    @GetMapping("/sort/name")
    public ResponseEntity<List<Product>> sortByName(
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        return ResponseEntity.ok(productService.sortByName(ascending));
    }
    
    // ========== Seller Operations ==========
    
    @GetMapping("/seller/{sellerId}")
    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public ResponseEntity<List<Product>> getProductsBySeller(@PathVariable Long sellerId) {
        return ResponseEntity.ok(productService.getProductsBySeller(sellerId));
    }
    
    // ========== Admin Operations ==========
    
    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Product>> getPendingProducts() {
        return ResponseEntity.ok(productService.getPendingProducts());
    }
    
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Product> approveProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.approveProduct(id));
    }
    
    @PutMapping("/{id}/certify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Product> certifyProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.certifyProduct(id));
    }
    
    // ========== Utility Endpoints ==========
    
    @GetMapping("/{id}/eco-rating-description")
    public ResponseEntity<Map<String, String>> getEcoRatingDescription(@PathVariable Long id) {
        String description = productService.getProductEcoRatingDescription(id);
        Map<String, String> response = new HashMap<>();
        response.put("description", description);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}/carbon-display")
    public ResponseEntity<Map<String, String>> getCarbonDisplay(@PathVariable Long id) {
        String carbonDisplay = productService.formatProductCarbonImpact(id);
        Map<String, String> response = new HashMap<>();
        response.put("carbonDisplay", carbonDisplay);
        return ResponseEntity.ok(response);
    }
}
