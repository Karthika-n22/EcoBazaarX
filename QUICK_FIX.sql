-- IMMEDIATE FIX for products not showing
-- Run this file in MySQL to approve all products

USE ecobazaar;

-- Step 1: Check current status
SELECT 'Before Fix - Product Count:' as status, COUNT(*) as count FROM products;
SELECT 'Before Fix - Approved:' as status, COUNT(*) as count FROM products WHERE approved = TRUE;

-- Step 2: Approve ALL products
UPDATE products SET approved = TRUE;

-- Step 3: Set eco-ratings for all products
UPDATE products 
SET eco_rating = CASE
    WHEN carbon_impact < 1.0 THEN 'A'
    WHEN carbon_impact < 3.0 THEN 'B'
    WHEN carbon_impact < 5.0 THEN 'C'
    ELSE 'D'
END;

-- Step 4: Verify the fix
SELECT 'After Fix - Product Count:' as status, COUNT(*) as count FROM products;
SELECT 'After Fix - Approved:' as status, COUNT(*) as count FROM products WHERE approved = TRUE;

-- Step 5: Show sample products
SELECT 
    id, 
    name, 
    price, 
    carbon_impact, 
    eco_rating, 
    approved,
    category
FROM products 
LIMIT 5;

-- Success message
SELECT 'FIX COMPLETE! Refresh your browser at http://localhost:8080/catalog.html' as message;
