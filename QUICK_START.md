# Quick Start Guide - Local Development

## 5-Minute Setup

### 1. Prerequisites
- ✅ Java 17 JDK installed
- ✅ MySQL 8.0 installed and running
- ✅ MySQL Workbench (you have this!) 
- ✅ Maven 3.8+ installed

### 2. Database Setup (Using MySQL Workbench)

**Option A: MySQL Workbench (Recommended - You Have This!)**
1. Open MySQL Workbench
2. Connect to localhost:3306 with:
   - Hostname: `localhost`
   - Port: `3306`
   - Username: `root`
   - Password: `your_mysql_password`
3. Click "File" → "Open SQL Script"
4. Select `init-database.sql` from `restaurant-reservation-api/src/main/resources/`
5. Click Execute (⚡ button) or press Ctrl+Enter
6. ✅ Database `restaurant_db` created with all tables!

**Option B: MySQL Command Line**
```bash
# Open MySQL CLI
mysql -u root -p

# When prompted, enter your MySQL Workbench password
# Then run:
mysql -u root -p < restaurant-reservation-api/src/main/resources/init-database.sql
```

### 3. Configure Application

**Update Database Credentials:**
1. Open: `restaurant-reservation-api/src/main/resources/application.properties`
2. Find this line:
   ```properties
   spring.datasource.password=your_mysql_root_password
   ```
3. Replace `your_mysql_root_password` with your actual MySQL root password (the one you use in Workbench)
4. Save the file

### 4. Start Backend (API)
```bash
cd restaurant-reservation-api

# Build and run
mvn clean install
mvn spring-boot:run

# ✅ API running on http://localhost:8080
# You'll see: "Started RestaurantReservationApiApplication in X seconds"
```

### 5. Start Frontend
**Option A: Using Python (Recommended)**
```bash
cd restaurant-reservation-ui
python -m http.server 3000
# ✅ Open http://localhost:3000
```

**Option B: Using Live Server (VS Code Extension)**
- Install "Live Server" extension
- Right-click index.html → "Open with Live Server"
- ✅ Auto-opens in browser

**Option C: Using Node.js**
```bash
npx http-server restaurant-reservation-ui -p 3000
```

### 6. Test the Application

1. **Register a new account**
   - Email: test@example.com
   - Password: Test@123
   - Name: Test User
   - Phone: 1234567890

2. **Login with credentials**

3. **Search restaurants**
   - Browse available restaurants (3 samples pre-loaded)

4. **Make a reservation**
   - Select restaurant → Check availability
   - Pick date/time and number of guests
   - Reserve a table

5. **View your reservations**
   - Click "My Reservations" section

---

## Sample Test Data (Pre-loaded)

### Restaurants
1. **Pizza Palace** - Italian cuisine, 5 tables
2. **Sushi Delight** - Japanese cuisine, 5 tables
3. **Burger House** - American cuisine, 3 tables

### Admin Account (Create manually)
```sql
INSERT INTO users VALUES (
  999, 'admin@restaurant.com', 
  '$2a$10$...bcrypt_hashed_password...', 
  'Admin User', '9876543210', 'ADMIN',
  NOW(), NOW()
);
```

---

## Common Commands

### Backend
```bash
cd restaurant-reservation-api

# Build
mvn clean package

# Run
mvn spring-boot:run

# Build JAR
mvn clean package -DskipTests

# Run JAR
java -jar target/restaurant-reservation-api-1.0.0.jar
```

### Database
```bash
# Access MySQL
mysql -u root -p restaurant_db

# Backup
mysqldump -u root -p restaurant_db > backup.sql

# Restore
mysql -u root -p restaurant_db < backup.sql

# View tables
SHOW TABLES;

# View restaurants
SELECT * FROM restaurants;

# View reservations
SELECT * FROM reservations;
```

### Frontend
```bash
cd restaurant-reservation-ui

# Simple HTTP server
python -m http.server 3000

# OR using npx
npx http-server . -p 3000
```

---

## API Testing (cURL)

```bash
# 1. Register User
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=testuser@example.com&password=Pass@123&fullName=Test User&phoneNumber=1234567890"

# 2. Login
TOKEN=$(curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"testuser@example.com","password":"Pass@123"}' \
  | jq -r '.token')

echo $TOKEN  # Copy this token

# 3. Get all restaurants
curl http://localhost:8080/api/restaurants

# 4. Check availability
curl "http://localhost:8080/api/availability/check?restaurantId=1&reservationDateTime=2024-12-20T19:00:00&numberOfGuests=4"

# 5. Make a reservation (with token)
curl -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "restaurantId": 1,
    "tableId": 1,
    "reservationDateTime": "2024-12-20T19:00:00",
    "numberOfGuests": 4,
    "specialRequests": "Window seat please"
  }'

# 6. View my reservations
curl http://localhost:8080/api/reservations/my-reservations \
  -H "Authorization: Bearer $TOKEN"
```

---

## Debug Tips

### Check Backend Logs
```bash
# In terminal running mvn spring-boot:run
# OR in IDE console

# Enable DEBUG logging by updating application.properties:
logging.level.com.restaurant=DEBUG
logging.level.org.springframework.web=DEBUG
```

### Check Frontend Console
```bash
# Press F12 in browser
# Go to Console tab
# Check for errors/warnings
# View Network tab for API calls
```

### Database Issues
```bash
# Check if MySQL is running
ps aux | grep mysql
# OR
sudo systemctl status mysql

# Check database connection
mysql -u root -p -e "SELECT 1"

# View slow queries
SET GLOBAL log_queries_not_using_indexes = ON;
SET GLOBAL long_query_time = 0.1;
```

---

## Port Configuration

If ports are in use, update:

**Backend** (Edit `application.properties`):
```properties
server.port=8081  # Change from 8080
```

**Frontend** (Edit `script.js`):
```javascript
const API_BASE_URL = 'http://localhost:8081/api';  // Match backend port
```

---

## Features Checklist

- ✅ User Registration & Login
- ✅ JWT Authentication
- ✅ Search restaurants
- ✅ Check table availability
- ✅ Make reservations
- ✅ View booking history
- ✅ Cancel reservations
- ✅ Role-based access (CUSTOMER/ADMIN)
- ✅ Real-time conflict detection
- ✅ Responsive UI
- ✅ Sample data pre-loaded

---

## Next Steps

1. **Customize** - Add your own restaurants in database
2. **Deploy** - See `AWS_DEPLOYMENT_GUIDE.md`
3. **Extend** - Add email notifications, payment processing
4. **Test** - Load testing with tools like JMeter or Apache Bench

---

## Support

For issues or questions, check:
- `README.md` - Full project documentation
- `AWS_DEPLOYMENT_GUIDE.md` - Deployment instructions
- API logs in terminal
- Browser developer console (F12)

---

**Happy Coding! 🍽️**
