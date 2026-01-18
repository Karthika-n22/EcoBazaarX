@echo off
echo ========================================
echo   🌱 EcoBazaar - Starting Application
echo ========================================
echo.

echo Checking Java version...
java -version
echo.

echo Checking MySQL connection...
mysql -u root -proot -e "SELECT 'MySQL is running!' as Status;" 2>nul
if errorlevel 1 (
    echo [ERROR] MySQL is not running or credentials are incorrect!
    echo Please start MySQL and ensure the password is 'root'
    echo Or update the password in src/main/resources/application.properties
    pause
    exit /b 1
)
echo [SUCCESS] MySQL is running!
echo.

echo Creating database if not exists...
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS ecobazaar;" 2>nul
echo [SUCCESS] Database ready!
echo.

echo Building the application...
call mvn clean install -DskipTests
if errorlevel 1 (
    echo [ERROR] Build failed!
    pause
    exit /b 1
)
echo [SUCCESS] Build completed!
echo.

echo Starting EcoBazaar application...
echo Server will be available at: http://localhost:8080
echo.
echo Default credentials:
echo - Admin: admin@ecobazaar.com / admin123
echo - Seller: seller@ecobazaar.com / seller123
echo - User: user@ecobazaar.com / user123
echo.
echo Press Ctrl+C to stop the server
echo ========================================
echo.

call mvn spring-boot:run
