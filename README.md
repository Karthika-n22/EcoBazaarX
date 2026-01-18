# 🌱 EcoBazaar - Carbon-Aware E-Commerce Platform

## Project Overview
EcoBazaar is an innovative, full-stack e-commerce solution focused on promoting environmentally responsible shopping. The platform provides users with transparent information on product carbon footprints, empowering them to make greener purchasing decisions.

## 🚀 Features

### User Features
- **User Authentication**: Secure registration and login with JWT-based authentication
- **Product Catalog**: Browse eco-friendly products with carbon footprint information
- **Smart Shopping Cart**: Real-time emissions summary and greener product recommendations
- **Carbon Dashboard**: Track personal carbon savings and shopping history
- **Eco Achievements**: Earn badges and milestones for sustainable shopping

### Seller Features
- **Product Management**: Create, update, and delete product listings
- **Carbon Data Input**: Manual or auto-calculated carbon footprint entry
- **Sales Analytics**: View sales statistics and carbon savings contributions
- **Inventory Management**: Track product stock levels

### Admin Features
- **User Management**: Manage users, sellers, and permissions
- **Product Verification**: Approve/verify eco-certified products
- **System Reports**: Generate sustainability reports and analytics
- **Dashboard**: Overview of platform metrics and environmental impact

## 🛠 Technology Stack

- **Backend**: Java 25, Spring Boot 4.0.2, Spring Security, JPA/Hibernate
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Database**: MySQL 8.x
- **Security**: JWT (JSON Web Tokens), BCrypt password hashing
- **Build Tool**: Maven

## 📋 Prerequisites

- Java JDK 25 or higher
- MySQL 8.x
- Maven 3.6+
- Web browser (Chrome, Firefox, Edge, etc.)

## ⚙️ Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd ecobazaarx
```

### 2. Configure MySQL Database
```bash
# Login to MySQL
mysql -u root -p

# Create database
CREATE DATABASE ecobazaar;

# Import schema (optional - Spring Boot will auto-create tables)
mysql -u root -p ecobazaar < database-schema.sql
```

### 3. Configure Application Properties
Edit `src/main/resources/application.properties`:

```properties
# Update if your MySQL password is different
spring.datasource.password=root

# Update MySQL username if different
spring.datasource.username=root
```

### 4. Build the Project
```bash
mvn clean install
```

### 5. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 🔐 Default User Credentials

### Admin Account
- **Email**: admin@ecobazaar.com
- **Password**: admin123
- **Access**: Full system administration

### Seller Account
- **Email**: seller@ecobazaar.com
- **Password**: seller123
- **Access**: Product management and analytics

### User Account
- **Email**: user@ecobazaar.com
- **Password**: user123
- **Access**: Shopping and carbon tracking

## 📱 Using the Application

### For Customers:
1. **Register/Login**: Navigate to `/register.html` or `/login.html`
2. **Browse Products**: Visit `/catalog.html` to see eco-friendly products
3. **View Details**: Click on any product to see carbon impact breakdown
4. **Add to Cart**: Add products and see real-time carbon emissions
5. **Checkout**: Complete purchase with carbon summary
6. **Dashboard**: View your carbon savings at `/dashboard.html`

### For Sellers:
1. **Login**: Use seller credentials
2. **Access Seller Panel**: Navigate to `/seller.html`
3. **Add Products**: Click "Add New Product" and fill in details
4. **Manage Inventory**: Update stock, prices, and carbon data
5. **View Analytics**: See sales and carbon impact statistics

### For Admins:
1. **Login**: Use admin credentials
2. **Access Admin Panel**: Navigate to `/admin.html`
3. **Manage Users**: View and moderate user accounts
4. **Verify Products**: Approve eco-certifications
5. **Generate Reports**: Download sustainability reports

## 🗂 Project Structure

```
ecobazaarx/
├── src/
│   ├── main/
│   │   ├── java/com/project/ecobazaarx/
│   │   │   ├── controller/          # REST API Controllers
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── model/               # JPA Entities
│   │   │   ├── repository/          # Database Repositories
│   │   │   ├── security/            # JWT & Security Config
│   │   │   ├── service/             # Business Logic
│   │   │   └── EcobazaarxApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/              # Frontend Files
│   │           ├── css/
│   │           ├── js/
│   │           └── *.html
│   └── test/                        # Unit Tests
├── pom.xml                          # Maven Configuration
├── database-schema.sql              # Database Schema
└── README.md
```

## 🔌 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create product (Seller/Admin)
- `PUT /api/products/{id}` - Update product (Seller/Admin)
- `DELETE /api/products/{id}` - Delete product (Seller/Admin)

### Cart
- `GET /api/cart` - Get user's cart
- `POST /api/cart/add` - Add item to cart
- `PUT /api/cart/update/{itemId}` - Update cart item
- `DELETE /api/cart/remove/{itemId}` - Remove from cart

### Orders
- `POST /api/orders/checkout` - Create order from cart
- `GET /api/orders` - Get user's orders
- `GET /api/orders/{id}` - Get order details

### Dashboard
- `GET /api/dashboard/stats` - Get user dashboard statistics
- `GET /api/carbon/report` - Get carbon report

### Admin
- `GET /api/admin/users` - Get all users
- `PUT /api/admin/users/{id}/verify` - Verify user/seller
- `GET /api/admin/products/pending` - Get pending product approvals

## 🎨 Key Features Implementation

### Carbon Footprint Calculation
Each product includes:
- **Manufacturing Impact**: 40% of total carbon
- **Transportation**: 30% of total carbon
- **Packaging**: 30% of total carbon

### Eco-Rating System
- **Low**: < 5 kg CO₂e (Green badge)
- **Medium**: 5-10 kg CO₂e (Yellow badge)
- **High**: > 10 kg CO₂e (Red badge)

### Smart Cart Recommendations
The cart analyzes items and suggests greener alternatives when high-carbon products are detected.

### Achievement System
Users earn badges for:
- First eco-friendly purchase
- Saving 50kg CO₂
- 10 eco-certified product purchases
- Monthly carbon reduction goals

## 🧪 Testing

Run tests using:
```bash
mvn test
```

## 🔧 Troubleshooting

### Database Connection Issues
- Verify MySQL is running: `systemctl status mysql` (Linux) or check Services (Windows)
- Check credentials in `application.properties`
- Ensure database `ecobazaar` exists

### Port Already in Use
```properties
# Change port in application.properties
server.port=8081
```

### JWT Token Issues
- Check `jwt.secret` in `application.properties`
- Clear browser local storage
- Re-login to get fresh token

## 📈 Future Enhancements

- [ ] Payment gateway integration
- [ ] Product recommendations using ML
- [ ] Mobile app (React Native)
- [ ] Social sharing of carbon savings
- [ ] Blockchain-based carbon credit system
- [ ] Advanced analytics dashboard
- [ ] Multi-language support

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is created for educational purposes.

## 👥 Authors

- **EcoBazaar Team** - *Initial work*

## 🙏 Acknowledgments

- Spring Boot Documentation
- Carbon footprint calculation methodology from environmental research
- UI/UX inspiration from leading e-commerce platforms

---

**Made with 💚 for a Greener Planet**
