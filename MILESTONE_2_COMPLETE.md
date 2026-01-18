# Milestone 2: Product Catalog & Carbon Footprint Management

## 🎯 Objective
Enable product listing, browsing, and carbon footprint visibility with comprehensive eco-rating and filtering capabilities.

## ✅ Completed Features

### 1. Product CRUD Operations
- ✅ **Create**: Sellers can add new products with carbon footprint data
- ✅ **Read**: Browse all approved products with eco-ratings
- ✅ **Update**: Edit product details and carbon impact
- ✅ **Delete**: Remove products from catalog

### 2. Carbon Footprint Integration

#### CarbonCalculationService
Located at: `src/main/java/com/project/ecobazaarx/service/CarbonCalculationService.java`

**Features:**
- Automatic eco-rating calculation based on carbon impact thresholds:
  - **Rating A (Excellent)**: < 1.0 kg CO₂e
  - **Rating B (Good)**: 1.0-3.0 kg CO₂e
  - **Rating C (Fair)**: 3.0-5.0 kg CO₂e
  - **Rating D (Poor)**: > 5.0 kg CO₂e

**Methods:**
- `calculateEcoRating(Product)`: Calculate rating for a product
- `assignEcoRating(Product)`: Calculate and assign rating to product
- `isEcoFriendly(Product)`: Check if product qualifies as eco-friendly (A or B rating)
- `calculateTotalCarbonImpact()`: Calculate total carbon for multiple products
- `getEcoRatingDescription()`: Get human-readable rating description
- `calculateCarbonSavings()`: Calculate savings compared to average
- `formatCarbonImpact()`: Format carbon values for display

### 3. Eco-Rating & Filtering

#### Backend Components

**ProductRepository** (`repository/ProductRepository.java`)
- `findByEcoRatingAndApprovedTrue()`: Filter by specific eco-rating
- `findEcoFriendlyProducts()`: Get products with A or B ratings
- `searchProducts()`: Search by name, category, or description
- `findByPriceRange()`: Filter by price range
- `findByCarbonRange()`: Filter by carbon footprint range
- `findAllOrderByCarbonImpactAsc()`: Sort by lowest carbon footprint
- `findAllOrderByEcoRatingAsc()`: Sort by best eco-rating
- `findWithFilters()`: Advanced multi-criteria filtering
- `findByApprovedFalse()`: Get products pending approval
- `findByCategoryAndEcoCertifiedAndApprovedTrue()`: Combined category and certification filter

**ProductService** (`service/ProductService.java`)

Key methods:
- `createProduct()`: Auto-calculates eco-rating on creation
- `updateProduct()`: Re-calculates eco-rating on update
- `searchProducts()`: Full-text search across name, details, category
- `getProductsByEcoRating()`: Filter by specific rating
- `getEcoFriendlyProducts()`: Get A & B rated products only
- `getEcoCertifiedProducts()`: Get certified products
- `filterByPriceRange()`: Price-based filtering
- `filterByCarbonRange()`: Carbon footprint filtering
- `sortByLowestCarbonFootprint()`: Sort by eco-friendliness
- `sortByHighestEcoRating()`: Sort by rating quality
- `searchFilterAndSort()`: Combined search, filter, and sort operations
- `getPendingProducts()`: Admin view of products awaiting approval

### 4. Product Discovery

#### Frontend Features

**Catalog Page** (`static/catalog.html`)
- Multi-criteria search
- Category filtering (8 categories)
- Eco-rating filtering (A, B, C, D)
- Eco-certified filtering
- Price range filtering
- Multiple sort options:
  - Lowest carbon footprint
  - Best eco rating
  - Price (ascending/descending)
  - Name (alphabetical)
- Real-time filtering
- Clear filters button
- Visual eco-badges with color coding
- Carbon footprint display per product

**Product Detail Page** (`static/product-detail.html`)
- Comprehensive carbon breakdown:
  - Manufacturing (40%)
  - Transportation (30%)
  - Packaging (30%)
- Eco-rating display with description
- Eco-certification badge
- Environmental impact assessment
- Eco-tips for conscious shopping
- Carbon level indicators (low/medium/high)

**Seller Dashboard** (`static/seller.html`)
- Product creation form with carbon impact field
- Carbon footprint validation
- Eco-rating preview
- Product statistics:
  - Total products
  - Approved products
  - Pending approval
  - Eco-certified count
- Edit/delete functionality
- Approval status indicators

**Admin Panel** (`static/admin.html`)
- Product verification table
- Approve pending products
- Certify low-carbon products (< 2.0 kg CO₂e)
- Filter by approval status
- View carbon impact and eco-ratings
- Delete non-compliant products

### 5. REST API Endpoints

#### ProductController (`controller/ProductController.java`)

**Basic Operations:**
- `GET /api/products` - Get all approved products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create product (Seller/Admin)
- `PUT /api/products/{id}` - Update product (Seller/Admin)
- `DELETE /api/products/{id}` - Delete product (Seller/Admin)

**Search Operations:**
- `GET /api/products/search` - Advanced search with filters
  - Query params: query, category, minPrice, maxPrice, ecoRating, ecoCertified, sortBy, ascending
- `GET /api/products/search/simple` - Simple text search

**Filter Operations:**
- `GET /api/products/category/{category}` - Filter by category
- `GET /api/products/eco-friendly` - Get eco-friendly products (A & B ratings)
- `GET /api/products/eco-rating/{rating}` - Filter by specific rating
- `GET /api/products/eco-certified` - Get certified products only
- `GET /api/products/filter/price` - Filter by price range
- `GET /api/products/filter/carbon` - Filter by carbon range

**Sort Operations:**
- `GET /api/products/sort/carbon` - Sort by lowest carbon footprint
- `GET /api/products/sort/eco-rating` - Sort by best eco-rating
- `GET /api/products/sort/price` - Sort by price (ascending/descending)
- `GET /api/products/sort/name` - Sort alphabetically

**Admin Operations:**
- `GET /api/products/pending` - Get pending products (Admin)
- `PUT /api/products/{id}/approve` - Approve product (Admin)
- `PUT /api/products/{id}/certify` - Eco-certify product (Admin)

**Seller Operations:**
- `GET /api/products/seller/{sellerId}` - Get seller's products

**Utility Endpoints:**
- `GET /api/products/{id}/eco-rating-description` - Get rating description
- `GET /api/products/{id}/carbon-display` - Get formatted carbon display

### 6. Database Schema

**Products Table** (`database-schema.sql`)
```sql
CREATE TABLE IF NOT EXISTS products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    details TEXT,
    price DECIMAL(10, 2) NOT NULL,
    carbon_impact DOUBLE NOT NULL,
    eco_certified BOOLEAN DEFAULT FALSE,
    eco_rating VARCHAR(1),              -- NEW: A, B, C, or D
    approved BOOLEAN DEFAULT FALSE,     -- NEW: Admin approval flag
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
    INDEX idx_eco_rating (eco_rating),  -- NEW
    INDEX idx_approved (approved)        -- NEW
);
```

### 7. Frontend Styling

**CSS Components** (`static/css/style.css`)
- `.eco-badge` - Base eco-rating badge
- `.eco-badge.rating-a` - Green (Excellent)
- `.eco-badge.rating-b` - Blue (Good)
- `.eco-badge.rating-c` - Orange (Fair)
- `.eco-badge.rating-d` - Red (Poor)
- `.eco-certified` - Green certification badge
- `.carbon-info` - Carbon footprint display styling

## 📊 Expected Output

### ✅ Fully Functional Eco-Aware Product Catalog
- Products displayed with eco-ratings and carbon footprints
- Visual color-coded badges for quick identification
- Filtering and sorting by environmental impact
- Transparent carbon data on every product

### ✅ Transparent Carbon Data Per Product
- Manual carbon footprint entry (CO₂e/kg)
- Automatic eco-rating calculation
- Carbon breakdown visualization on detail pages
- Environmental impact assessment
- Comparison with category averages

## 🚀 How to Use

### For Sellers:
1. Navigate to **Seller Dashboard** (`/seller.html`)
2. Click "Add New Product"
3. Fill in product details including **Carbon Impact** (kg CO₂e)
4. System automatically calculates and assigns eco-rating
5. Product enters pending approval state
6. Edit or delete products from dashboard

### For Admins:
1. Go to **Admin Panel** (`/admin.html`)
2. Select "Product Verification" tab
3. Review pending products with carbon impact data
4. Click "Approve" to make product public
5. Click "Certify" on low-carbon products (< 2.0 kg CO₂e)
6. Filter by approval status or certification

### For Customers:
1. Browse products at **Catalog** (`/catalog.html`)
2. Use filters:
   - Search by name/description
   - Filter by category
   - Filter by eco-rating (A, B, C, D)
   - Filter by eco-certified status
   - Set price range
3. Sort by:
   - Lowest carbon footprint
   - Best eco-rating
   - Price
   - Name
4. Click product for detailed carbon breakdown
5. View environmental impact assessment
6. Make informed eco-conscious purchasing decisions

## 🔍 Testing

### Test Eco-Rating Calculation:
1. Create product with carbon_impact = 0.8 kg → Should get Rating A
2. Create product with carbon_impact = 2.0 kg → Should get Rating B
3. Create product with carbon_impact = 4.0 kg → Should get Rating C
4. Create product with carbon_impact = 6.0 kg → Should get Rating D

### Test Filtering:
1. Filter by "Eco-Certified Only" → Shows only certified products
2. Filter by "Rating A" → Shows only excellent products
3. Filter by price range → Shows products within range
4. Combine filters → All criteria applied

### Test Sorting:
1. Sort by "Lowest Carbon Footprint" → Products ordered by carbon_impact ASC
2. Sort by "Best Eco Rating" → Products ordered by eco_rating (A first)
3. Sort by "Price: Low to High" → Products ordered by price ASC

### Test Search:
1. Search "organic" → Matches products with "organic" in name or details
2. Search by category name → Matches products in that category

## 📁 Files Modified/Created

### Backend:
- ✅ `database-schema.sql` - Added eco_rating and approved columns
- ✅ `model/Product.java` - Already had required fields
- ✅ `service/CarbonCalculationService.java` - **NEW** - Carbon calculation logic
- ✅ `service/ProductService.java` - Enhanced with search/filter/sort
- ✅ `repository/ProductRepository.java` - Added custom queries
- ✅ `controller/ProductController.java` - Added comprehensive endpoints
- ✅ `controller/AdminController.java` - Already had approve/certify endpoints

### Frontend:
- ✅ `static/catalog.html` - Enhanced with filters and sorting
- ✅ `static/product-detail.html` - Already has carbon breakdown display
- ✅ `static/seller.html` - Already has carbon impact field
- ✅ `static/admin.html` - Already has product approval interface
- ✅ `static/css/style.css` - Already has eco-badge styling

## 🎉 Milestone 2 Complete!

All features have been successfully implemented:
- ✅ Product CRUD operations with carbon tracking
- ✅ Automatic eco-rating calculation
- ✅ Advanced search, filter, and sort capabilities
- ✅ Admin product approval workflow
- ✅ Eco-certification for low-carbon products
- ✅ Transparent carbon data visualization
- ✅ Comprehensive REST API
- ✅ User-friendly frontend interfaces

The system now provides full transparency into product carbon footprints, enabling users to make environmentally conscious purchasing decisions!
