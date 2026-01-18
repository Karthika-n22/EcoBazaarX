-- Quick check and fix for products

-- Check if products exist
SELECT COUNT(*) as total_products FROM products;

-- Check how many are approved
SELECT approved, COUNT(*) as count FROM products GROUP BY approved;

-- Check products with their approval status
SELECT id, name, approved, eco_rating, carbon_impact, eco_certified 
FROM products 
LIMIT 10;

-- If products exist but aren't approved, run this to approve them all:
-- UPDATE products SET approved = TRUE WHERE approved = FALSE;

-- Or approve specific products:
-- UPDATE products SET approved = TRUE WHERE id IN (1,2,3,4,5,6,7,8,9,10);
