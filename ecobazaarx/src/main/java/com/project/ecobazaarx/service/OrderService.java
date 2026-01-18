package com.project.ecobazaarx.service;

import com.project.ecobazaarx.model.*;
import com.project.ecobazaarx.repository.CarbonReportRepository;
import com.project.ecobazaarx.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private CarbonReportRepository carbonReportRepository;
    
    @Transactional
    public Order createOrder(Long userId, String shippingAddress) {
        Cart cart = cartService.getCartByUserId(userId);
        
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
        
        Order order = new Order();
        order.setUserId(userId);
        order.setShippingAddress(shippingAddress);
        order.setOrderDate(LocalDateTime.now());
        
        List<OrderItem> orderItems = new ArrayList<>();
        double totalPrice = 0.0;
        double totalCarbon = 0.0;
        
        for (CartItem cartItem : cart.getItems()) {
            Product product = productService.getProductById(cartItem.getProductId());
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getPrice());
            orderItem.setCarbonImpact(product.getCarbonImpact());
            
            orderItems.add(orderItem);
            
            totalPrice += product.getPrice() * cartItem.getQuantity();
            totalCarbon += product.getCarbonImpact() * cartItem.getQuantity();
        }
        
        order.setOrderItems(orderItems);
        order.setTotalPrice(totalPrice);
        order.setTotalCarbon(totalCarbon);
        order.setStatus("CONFIRMED");
        
        Order savedOrder = orderRepository.save(order);
        
        // Update carbon report
        updateCarbonReport(userId, totalCarbon, totalPrice);
        
        // Clear cart
        cartService.clearCart(userId);
        
        return savedOrder;
    }
    
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
    
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }
    
    private void updateCarbonReport(Long userId, double carbonSpent, double moneySpent) {
        String month = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        
        CarbonReport report = carbonReportRepository.findByUserIdAndMonth(userId, month)
                .orElseGet(() -> {
                    CarbonReport newReport = new CarbonReport();
                    newReport.setUserId(userId);
                    newReport.setMonth(month);
                    newReport.setCarbonSaved(0.0);
                    newReport.setTotalSpent(0.0);
                    newReport.setEcoPurchases(0);
                    return newReport;
                });
        
        report.setTotalSpent(report.getTotalSpent() + moneySpent);
        
        // Calculate carbon saved compared to average (assume average is 10kg CO2 per order)
        double averageCarbon = 10.0;
        if (carbonSpent < averageCarbon) {
            report.setCarbonSaved(report.getCarbonSaved() + (averageCarbon - carbonSpent));
            report.setEcoPurchases(report.getEcoPurchases() + 1);
        }
        
        carbonReportRepository.save(report);
    }
}
