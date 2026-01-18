-- FIX: Approve all products and ensure they have eco-ratings

-- First, let's see what we have
SELECT 
    id, 
    name, 
    price, 
    carbon_impact, 
    eco_rating, 
    approved, 
    eco_certified 
FROM products 
ORDER BY id;

-- Fix 1: Approve all products
UPDATE products SET approved = TRUE;

-- Fix 2: Calculate and set eco-ratings for products that don't have them
UPDATE products 
SET eco_rating = CASE
    WHEN carbon_impact < 1.0 THEN 'A'
    WHEN carbon_impact < 3.0 THEN 'B'
    WHEN carbon_impact < 5.0 THEN 'C'
    ELSE 'D'
END
WHERE eco_rating IS NULL OR eco_rating = '';

-- Verify the fixes
SELECT 
    id, 
    name, 
    price, 
    carbon_impact, 
    eco_rating, 
    approved, 
    eco_certified 
FROM products 
ORDER BY carbon_impact ASC;

-- Check counts
SELECT 
    'Total Products' as metric, 
    COUNT(*) as count 
FROM products
UNION ALL
SELECT 
    'Approved Products', 
    COUNT(*) 
FROM products 
WHERE approved = TRUE
UNION ALL
SELECT 
    'Eco-Certified Products', 
    COUNT(*) 
FROM products 
WHERE eco_certified = TRUE
UNION ALL
SELECT 
    CONCAT('Rating ', eco_rating), 
    COUNT(*) 
FROM products 
GROUP BY eco_rating
ORDER BY metric;
