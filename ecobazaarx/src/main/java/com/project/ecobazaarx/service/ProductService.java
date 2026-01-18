package com.project.ecobazaarx.service;

import com.project.ecobazaarx.model.Product;
import com.project.ecobazaarx.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findByApprovedTrue();
    }
    
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    public List<Product> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCase(query);
    }
    
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> getEcoFriendlyProducts() {
        return productRepository.findByEcoCertified(true);
    }
    
    public List<Product> getProductsBySeller(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }
    
    public Product createProduct(Product product) {
        product.setApproved(false);
        calculateEcoRating(product);
        return productRepository.save(product);
    }
    
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setDetails(productDetails.getDetails());
        product.setPrice(productDetails.getPrice());
        product.setCarbonImpact(productDetails.getCarbonImpact());
        product.setCategory(productDetails.getCategory());
        product.setStock(productDetails.getStock());
        product.setImageUrl(productDetails.getImageUrl());
        calculateEcoRating(product);
        return productRepository.save(product);
    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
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
    
    private void calculateEcoRating(Product product) {
        double carbon = product.getCarbonImpact();
        if (carbon < 1.0) {
            product.setEcoRating("A");
        } else if (carbon < 3.0) {
            product.setEcoRating("B");
        } else if (carbon < 5.0) {
            product.setEcoRating("C");
        } else {
            product.setEcoRating("D");
        }
    }
}
