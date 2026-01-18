#!/bin/bash

echo "========================================"
echo "  🌱 EcoBazaar - Starting Application"
echo "========================================"
echo ""

echo "Checking Java version..."
java -version
echo ""

echo "Checking MySQL connection..."
if mysql -u root -proot -e "SELECT 'MySQL is running!' as Status;" 2>/dev/null; then
    echo "[SUCCESS] MySQL is running!"
else
    echo "[ERROR] MySQL is not running or credentials are incorrect!"
    echo "Please start MySQL and ensure the password is 'root'"
    echo "Or update the password in src/main/resources/application.properties"
    exit 1
fi
echo ""

echo "Creating database if not exists..."
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS ecobazaar;" 2>/dev/null
echo "[SUCCESS] Database ready!"
echo ""

echo "Building the application..."
./mvnw clean install -DskipTests
if [ $? -ne 0 ]; then
    echo "[ERROR] Build failed!"
    exit 1
fi
echo "[SUCCESS] Build completed!"
echo ""

echo "Starting EcoBazaar application..."
echo "Server will be available at: http://localhost:8080"
echo ""
echo "Default credentials:"
echo "- Admin: admin@ecobazaar.com / admin123"
echo "- Seller: seller@ecobazaar.com / seller123"
echo "- User: user@ecobazaar.com / user123"
echo ""
echo "Press Ctrl+C to stop the server"
echo "========================================"
echo ""

./mvnw spring-boot:run
