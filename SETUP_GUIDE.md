# 🚀 Quick Setup Guide - EcoBazaar

## Step-by-Step Installation

### Step 1: Install Prerequisites

#### Install Java 25 (or Java 17+)
- **Windows**: Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/)
- **Linux**: `sudo apt install openjdk-17-jdk` or `sudo yum install java-17-openjdk`
- **Mac**: `brew install openjdk@17`

Verify installation:
```bash
java -version
```

#### Install MySQL 8.x
- **Windows**: Download from [MySQL Downloads](https://dev.mysql.com/downloads/installer/)
- **Linux**: `sudo apt install mysql-server` or `sudo yum install mysql-server`
- **Mac**: `brew install mysql`

Start MySQL service:
- **Windows**: Services → MySQL → Start
- **Linux**: `sudo systemctl start mysql`
- **Mac**: `brew services start mysql`

Set root password to `root` (or update in application.properties):
```bash
mysql -u root -p
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
FLUSH PRIVILEGES;
```

#### Install Maven (Optional - project includes Maven wrapper)
- **Windows**: Download from [Maven Downloads](https://maven.apache.org/download.cgi)
- **Linux**: `sudo apt install maven` or `sudo yum install maven`
- **Mac**: `brew install maven`

### Step 2: Setup Database

#### Option 1: Automatic (Recommended)
Spring Boot will automatically create tables when you first run the application.

#### Option 2: Manual Setup
Run the provided SQL script:
```bash
mysql -u root -proot < database-schema.sql
```

This creates:
- Database: `ecobazaar`
- All required tables
- Sample data with 3 users and 15 products

### Step 3: Configure Application

Open `src/main/resources/application.properties` and verify:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/ecobazaar?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root    # Change if your password is different

# Server Port
server.port=8080    # Change if port 8080 is already in use
```

### Step 4: Run the Application

#### Using Startup Script (Easiest):

**Windows:**
```bash
start.bat
```

**Linux/Mac:**
```bash
chmod +x start.sh
./start.sh
```

#### Using Maven Wrapper:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

#### Using Maven (if installed):
```bash
mvn spring-boot:run
```

### Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

You should see the EcoBazaar homepage!

## 🔐 Login Credentials

### Administrator
- **URL**: http://localhost:8080/login.html
- **Email**: admin@ecobazaar.com
- **Password**: admin123
- **Access**: http://localhost:8080/admin.html

### Seller
- **URL**: http://localhost:8080/login.html
- **Email**: seller@ecobazaar.com
- **Password**: seller123
- **Access**: http://localhost:8080/seller.html

### Regular User
- **URL**: http://localhost:8080/login.html
- **Email**: user@ecobazaar.com
- **Password**: user123

Or create your own account at: http://localhost:8080/register.html

## 📱 Navigation Guide

### For All Users:
1. **Home Page**: `http://localhost:8080/` or `http://localhost:8080/index.html`
2. **Login**: `http://localhost:8080/login.html`
3. **Register**: `http://localhost:8080/register.html`
4. **Product Catalog**: `http://localhost:8080/catalog.html`
5. **Product Details**: Click any product in the catalog
6. **Shopping Cart**: `http://localhost:8080/cart.html`
7. **Dashboard**: `http://localhost:8080/dashboard.html`

### For Sellers:
8. **Seller Dashboard**: `http://localhost:8080/seller.html`
   - Add new products
   - Manage existing products
   - View sales analytics
   - Track carbon impact

### For Admins:
9. **Admin Panel**: `http://localhost:8080/admin.html`
   - Manage users
   - Verify products
   - View system statistics
   - Generate reports

## 🛠 Common Issues & Solutions

### Issue 1: Port 8080 Already in Use
**Solution**: Change port in `application.properties`:
```properties
server.port=8081
```
Then access at `http://localhost:8081`

### Issue 2: MySQL Connection Failed
**Solution**:
1. Check MySQL is running: `mysql -u root -p`
2. Verify password matches in `application.properties`
3. Ensure database exists: `CREATE DATABASE ecobazaar;`

### Issue 3: "Access Denied for User 'root'"
**Solution**:
```bash
mysql -u root -p
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
FLUSH PRIVILEGES;
```

### Issue 4: Build Fails
**Solution**:
```bash
# Clean and rebuild
mvnw clean install -DskipTests

# Or
mvn clean install -DskipTests
```

### Issue 5: Pages Show 404 Error
**Solution**:
- Ensure application started successfully (check console for "Started EcobazaarxApplication")
- Try accessing: `http://localhost:8080/index.html` directly

### Issue 6: JWT Token Errors
**Solution**:
- Clear browser cache and local storage (F12 → Application → Local Storage → Clear)
- Log out and log in again

## 📊 Testing the Features

### 1. Test User Registration
- Go to `/register.html`
- Fill in: Name, Email, Password
- Select Role: USER
- Click Register

### 2. Test Product Browsing
- Go to `/catalog.html`
- Products should load with carbon footprint badges
- Filter by eco-certified products
- Search for products

### 3. Test Shopping Cart
- Click "Add to Cart" on any product
- View cart at `/cart.html`
- See real-time carbon emissions summary
- Update quantities
- Remove items

### 4. Test Checkout
- In cart, click "Proceed to Checkout"
- Order should be created
- Check dashboard for order history

### 5. Test Seller Functions (Login as Seller)
- Go to `/seller.html`
- Click "Add New Product"
- Fill in product details including carbon impact
- Save product
- Product should appear in catalog

### 6. Test Admin Functions (Login as Admin)
- Go to `/admin.html`
- View all users
- View all products
- Generate reports

## 🎯 Next Steps

1. **Explore the Dashboard**: See your carbon savings
2. **Add Products**: If you're a seller, list eco-friendly items
3. **Make Purchases**: Test the complete shopping flow
4. **Check Analytics**: View carbon impact reports
5. **Customize**: Modify colors, styles in `static/css/style.css`

## 📝 Development Tips

### Hot Reload (No Restart Needed)
For frontend changes (HTML/CSS/JS):
- Just refresh the browser (Ctrl+F5)
- No need to restart server

For backend changes (Java):
- Stop server (Ctrl+C)
- Run again: `mvnw spring-boot:run`

### Database Reset
To reset database:
```bash
mysql -u root -proot -e "DROP DATABASE ecobazaar;"
mysql -u root -proot < database-schema.sql
```

### View Logs
Application logs appear in the console. Look for:
- `INFO` - Normal operations
- `ERROR` - Problems that need attention

### API Testing
Use tools like Postman or curl:
```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@ecobazaar.com","password":"user123"}'

# Get Products
curl http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

## 🎓 Learning Resources

- **Spring Boot**: https://spring.io/guides
- **JWT**: https://jwt.io/introduction
- **MySQL**: https://dev.mysql.com/doc/
- **REST APIs**: https://restfulapi.net/

## 💬 Need Help?

If you encounter issues not covered here:
1. Check the console/terminal for error messages
2. Review the `README.md` for detailed information
3. Verify all prerequisites are correctly installed
4. Ensure MySQL is running and accessible

---

**Happy Coding! 🌱 Let's build a greener future together!**
