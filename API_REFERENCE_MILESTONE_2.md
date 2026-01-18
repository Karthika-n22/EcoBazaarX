# Product Catalog API Reference - Milestone 2

## Base URL
```
http://localhost:8080/api
```

## Authentication
Most endpoints require JWT token in Authorization header:
```
Authorization: Bearer <your_jwt_token>
```

## Product Endpoints

### Public Endpoints (No Auth Required)

#### Get All Products
```http
GET /products
```
Returns all approved products with eco-ratings.

**Response:**
```json
[
  {
    "id": 1,
    "name": "Organic Cotton T-Shirt",
    "details": "100% organic cotton",
    "price": 29.99,
    "carbonImpact": 3.5,
    "ecoRating": "C",
    "ecoCertified": true,
    "approved": true,
    "category": "Clothing",
    "stock": 100,
    "imageUrl": "https://...",
    "sellerId": 2
  }
]
```

#### Get Product by ID
```http
GET /products/{id}
```

#### Simple Search
```http
GET /products/search/simple?query=organic
```

#### Advanced Search & Filter
```http
GET /products/search?query=cotton&category=Clothing&minPrice=20&maxPrice=50&ecoRating=B&ecoCertified=true&sortBy=carbon&ascending=true
```

**Query Parameters:**
- `query` (optional) - Search text
- `category` (optional) - Filter by category
- `minPrice` (optional) - Minimum price
- `maxPrice` (optional) - Maximum price
- `ecoRating` (optional) - A, B, C, or D
- `ecoCertified` (optional) - true/false
- `sortBy` (optional) - carbon, price, name, ecorating
- `ascending` (optional) - true/false (default: true)

#### Filter by Category
```http
GET /products/category/Clothing
```

#### Get Eco-Friendly Products (A & B ratings)
```http
GET /products/eco-friendly
```

#### Filter by Eco-Rating
```http
GET /products/eco-rating/A
```

#### Get Eco-Certified Products
```http
GET /products/eco-certified
```

#### Filter by Price Range
```http
GET /products/filter/price?minPrice=10&maxPrice=50
```

#### Filter by Carbon Range
```http
GET /products/filter/carbon?minCarbon=0&maxCarbon=5
```

#### Sort by Lowest Carbon
```http
GET /products/sort/carbon
```

#### Sort by Eco-Rating
```http
GET /products/sort/eco-rating
```

#### Sort by Price
```http
GET /products/sort/price?ascending=true
```

#### Sort by Name
```http
GET /products/sort/name?ascending=true
```

#### Get Eco-Rating Description
```http
GET /products/{id}/eco-rating-description
```
**Response:**
```json
{
  "description": "Good - Low carbon footprint (1.0-3.0 kg CO₂e)"
}
```

#### Get Formatted Carbon Display
```http
GET /products/{id}/carbon-display
```
**Response:**
```json
{
  "carbonDisplay": "3.50 kg CO₂e"
}
```

---

### Seller/Admin Endpoints (Auth Required)

#### Create Product
```http
POST /products
```
**Required Roles:** SELLER, ADMIN

**Request Body:**
```json
{
  "name": "Bamboo Water Bottle",
  "details": "Reusable bamboo water bottle",
  "price": 19.99,
  "carbonImpact": 2.1,
  "category": "Accessories",
  "stock": 50,
  "imageUrl": "https://...",
  "sellerId": 2
}
```

**Response:**
```json
{
  "id": 16,
  "name": "Bamboo Water Bottle",
  "ecoRating": "B",
  "approved": false,
  "ecoCertified": false,
  ...
}
```

Note: `ecoRating` is automatically calculated. Product starts with `approved: false`.

#### Update Product
```http
PUT /products/{id}
```
**Required Roles:** SELLER, ADMIN

**Request Body:** Same as Create Product

Note: `ecoRating` is recalculated on update.

#### Delete Product
```http
DELETE /products/{id}
```
**Required Roles:** SELLER, ADMIN

**Response:**
```json
{
  "message": "Product deleted successfully"
}
```

#### Get Seller's Products
```http
GET /products/seller/{sellerId}
```
**Required Roles:** SELLER, ADMIN

---

### Admin-Only Endpoints

#### Get Pending Products
```http
GET /products/pending
```
**Required Role:** ADMIN

Returns products awaiting approval.

#### Approve Product
```http
PUT /products/{id}/approve
```
**Required Role:** ADMIN

Makes product visible to customers.

**Response:**
```json
{
  "id": 16,
  "approved": true,
  ...
}
```

#### Certify Product as Eco-Friendly
```http
PUT /products/{id}/certify
```
**Required Role:** ADMIN

Marks product as eco-certified (should be used for products with carbon impact < 2.0 kg).

**Response:**
```json
{
  "id": 16,
  "ecoCertified": true,
  ...
}
```

---

## Eco-Rating System

Products are automatically assigned ratings based on carbon impact:

| Rating | Carbon Impact | Color | Description |
|--------|--------------|-------|-------------|
| **A** | < 1.0 kg CO₂e | 🟢 Green | Excellent - Very low carbon footprint |
| **B** | 1.0-3.0 kg CO₂e | 🔵 Blue | Good - Low carbon footprint |
| **C** | 3.0-5.0 kg CO₂e | 🟠 Orange | Fair - Moderate carbon footprint |
| **D** | > 5.0 kg CO₂e | 🔴 Red | Poor - High carbon footprint |

---

## Example Workflows

### Seller Adds Product
1. POST `/products` with product data including `carbonImpact`
2. System calculates `ecoRating` automatically
3. Product created with `approved: false`
4. Admin reviews and approves via PUT `/products/{id}/approve`
5. Product becomes visible to customers

### Customer Searches for Eco-Friendly Products
1. GET `/products/eco-friendly` - Gets A & B rated products
2. GET `/products/search?ecoRating=A&sortBy=carbon&ascending=true` - A-rated sorted by lowest carbon
3. GET `/products/eco-certified` - Gets certified products only

### Admin Certifies Low-Carbon Product
1. GET `/products/pending` - Review pending products
2. PUT `/products/{id}/approve` - Approve product
3. PUT `/products/{id}/certify` - Certify if carbon < 2.0 kg
4. Product shows eco-certified badge

---

## Response Status Codes

- `200 OK` - Successful request
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Insufficient permissions
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

---

## Testing with cURL

### Get all products
```bash
curl http://localhost:8080/api/products
```

### Search for organic products
```bash
curl "http://localhost:8080/api/products/search/simple?query=organic"
```

### Create product (requires auth token)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Eco Product",
    "details": "Sustainable item",
    "price": 29.99,
    "carbonImpact": 1.5,
    "category": "Home",
    "stock": 100,
    "sellerId": 2
  }'
```

### Approve product (admin only)
```bash
curl -X PUT http://localhost:8080/api/products/1/approve \
  -H "Authorization: Bearer ADMIN_TOKEN"
```

---

## Frontend Integration

### JavaScript Example
```javascript
// Get all products
const products = await apiRequest('/products');

// Search with filters
const filtered = await apiRequest(
  '/products/search?query=cotton&ecoRating=A&sortBy=carbon'
);

// Create product
const newProduct = await apiRequest('/products', 'POST', {
  name: 'Eco Bottle',
  carbonImpact: 1.2,
  price: 19.99,
  sellerId: userId
});

// Approve product (admin)
await apiRequest(`/products/${productId}/approve`, 'PUT');
```

---

**For complete implementation details, see:** `MILESTONE_2_COMPLETE.md`
