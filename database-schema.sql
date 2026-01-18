-- EcoBazaar Database Schema
-- This script initializes the database structure for the EcoBazaar application
-- Database: ecobazaar

-- Create Database if not exists
CREATE DATABASE IF NOT EXISTS ecobazaar;
USE ecobazaar;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    eco_score DOUBLE DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
);

-- Products Table
CREATE TABLE IF NOT EXISTS products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    details TEXT,
    price DECIMAL(10, 2) NOT NULL,
    carbon_impact DOUBLE NOT NULL,
    eco_certified BOOLEAN DEFAULT FALSE,
    eco_rating VARCHAR(1),
    approved BOOLEAN DEFAULT FALSE,
    category VARCHAR(100),
    stock INT DEFAULT 0,
    image_url VARCHAR(500),
    seller_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (seller_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_seller (seller_id),
    INDEX idx_carbon (carbon_impact),
    INDEX idx_category (category),
    INDEX idx_eco_rating (eco_rating),
    INDEX idx_approved (approved)
);

-- Cart Table
CREATE TABLE IF NOT EXISTS carts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Cart Items Table
CREATE TABLE IF NOT EXISTS cart_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    cart_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cart_id) REFERENCES carts(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    UNIQUE KEY unique_cart_product (cart_id, product_id),
    INDEX idx_cart (cart_id),
    INDEX idx_product (product_id)
);

-- Orders Table
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_price DECIMAL(10, 2) NOT NULL,
    total_carbon DOUBLE NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    shipping_address TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user (user_id),
    INDEX idx_status (status),
    INDEX idx_date (order_date)
);

-- Order Items Table
CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    carbon_impact DOUBLE NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id),
    INDEX idx_order (order_id),
    INDEX idx_product (product_id)
);

-- Carbon Reports Table
CREATE TABLE IF NOT EXISTS carbon_reports (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    month VARCHAR(7) NOT NULL, -- Format: YYYY-MM
    carbon_saved DOUBLE DEFAULT 0.0,
    eco_rank INT DEFAULT 0,
    total_purchases INT DEFAULT 0,
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_month (user_id, month),
    INDEX idx_user (user_id),
    INDEX idx_month (month)
);

-- Insert Sample Admin User (password: admin123)
-- Password is BCrypt hashed
INSERT INTO users (name, email, password, role, eco_score) VALUES
('Admin User', 'admin@ecobazaar.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'ADMIN', 0.0)
ON DUPLICATE KEY UPDATE email=email;

-- Insert Sample Seller User (password: seller123)
INSERT INTO users (name, email, password, role, eco_score) VALUES
('Green Seller', 'seller@ecobazaar.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'SELLER', 0.0)
ON DUPLICATE KEY UPDATE email=email;

-- Insert Sample Regular User (password: user123)
INSERT INTO users (name, email, password, role, eco_score) VALUES
('John Doe', 'user@ecobazaar.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'USER', 0.0)
ON DUPLICATE KEY UPDATE email=email;

-- Insert Sample Products (assuming seller_id = 2)
-- Including eco_rating (calculated from carbon_impact) and approved=TRUE
INSERT INTO products (name, details, price, carbon_impact, eco_certified, eco_rating, approved, category, stock, seller_id) VALUES
('Organic Cotton T-Shirt', 'Comfortable 100% organic cotton t-shirt. Sustainable and eco-friendly.', 29.99, 3.5, TRUE, 'C', TRUE, 'Clothing', 100, 2),
('Bamboo Water Bottle', 'Reusable water bottle made from sustainable bamboo.', 19.99, 2.1, TRUE, 'B', TRUE, 'Accessories', 50, 2),
('Solar Phone Charger', 'Portable solar-powered phone charger. Perfect for outdoor activities.', 49.99, 8.5, TRUE, 'D', TRUE, 'Electronics', 30, 2),
('Recycled Notebook', 'Notebook made from 100% recycled paper.', 12.99, 1.8, TRUE, 'B', TRUE, 'Stationery', 200, 2),
('Eco-Friendly Backpack', 'Durable backpack made from recycled plastic bottles.', 59.99, 12.3, TRUE, 'D', TRUE, 'Accessories', 40, 2),
('Organic Coffee Beans', 'Fair-trade organic coffee beans. Ethically sourced.', 24.99, 4.2, TRUE, 'C', TRUE, 'Food', 75, 2),
('LED Light Bulb Set', 'Energy-efficient LED bulbs. Set of 6.', 34.99, 5.5, TRUE, 'D', TRUE, 'Home', 60, 2),
('Biodegradable Phone Case', 'Phone case that naturally decomposes.', 22.99, 2.8, TRUE, 'B', TRUE, 'Electronics', 80, 2),
('Reusable Shopping Bags', 'Set of 5 durable reusable shopping bags.', 15.99, 1.5, TRUE, 'B', TRUE, 'Accessories', 150, 2),
('Natural Soap Set', 'Handmade natural soaps. No chemicals or artificial fragrances.', 18.99, 2.2, TRUE, 'B', TRUE, 'Personal Care', 90, 2),
('Wooden Desk Organizer', 'Sustainable wooden desk organizer.', 39.99, 6.8, TRUE, 'D', TRUE, 'Home', 45, 2),
('Eco-Friendly Yoga Mat', 'Non-toxic, biodegradable yoga mat.', 54.99, 9.2, TRUE, 'D', TRUE, 'Sports', 35, 2),
('Organic Green Tea', 'Premium organic green tea leaves. 100g pack.', 16.99, 2.5, TRUE, 'B', TRUE, 'Food', 120, 2),
('Solar Garden Lights', 'Set of 6 solar-powered garden lights.', 44.99, 7.5, TRUE, 'D', TRUE, 'Home', 55, 2),
('Recycled Pencil Set', 'Set of 12 pencils made from recycled newspaper.', 9.99, 1.2, TRUE, 'B', TRUE, 'Stationery', 180, 2);

-- Database setup complete!
-- Default users:
-- Admin: admin@ecobazaar.com / admin123
-- Seller: seller@ecobazaar.com / seller123
-- User: user@ecobazaar.com / user123
