#!/bin/bash
# MySQL Workbench Quick Connection Reference
# Save this file for quick reference

## 🔌 YOUR MySQL CONNECTION DETAILS

Hostname: localhost
Port: 3306
Username: root
Password: <your_mysql_root_password>
Default Schema: restaurant_db

## 📝 CONNECTION STRING (if needed)
jdbc:mysql://localhost:3306/restaurant_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true

## 🎯 APPLICATION URLS (Once Running)

Backend API: http://localhost:8080
Frontend UI: http://localhost:3000

## 🗄️ DATABASE DETAILS

Database Name: restaurant_db
Tables: users, restaurants, tables, reservations
Sample Data: 3 restaurants with 13 tables

## 📁 KEY FILES LOCATIONS

Database Script:
  c:\Myproject\Hotel_Reservation\restaurant-reservation-api\src\main\resources\init-database.sql

Backend Config:
  c:\Myproject\Hotel_Reservation\restaurant-reservation-api\src\main\resources\application.properties

Frontend Files:
  c:\Myproject\Hotel_Reservation\restaurant-reservation-ui\index.html
  c:\Myproject\Hotel_Reservation\restaurant-reservation-ui\styles.css
  c:\Myproject\Hotel_Reservation\restaurant-reservation-ui\script.js

## 🚀 QUICK COMMANDS

# Database
mysql -u root -p < init-database.sql

# Backend
cd restaurant-reservation-api
mvn clean install
mvn spring-boot:run

# Frontend
cd restaurant-reservation-ui
python -m http.server 3000

## ✅ VERIFICATION

Check Backend Running:
  - Browser: http://localhost:8080/swagger-ui.html (if enabled)
  - Or: http://localhost:8080/api/restaurants

Check Frontend Running:
  - Browser: http://localhost:3000

Check Database:
  - MySQL Workbench: Connect to localhost:3306
  - Select restaurant_db schema
  - Query: SELECT * FROM users;

## 📞 TROUBLESHOOTING

Password Issues:
  - Windows Services → MySQL80 → Properties
  - Or use MySQL Workbench to reset

Port Conflicts:
  - Change in application.properties (backend port 8080)
  - Change in python command (frontend port 3000)

Connection Refused:
  - Verify MySQL service is running
  - Verify port 3306 not blocked by firewall

## 🎓 LEARNING PATHS

Just Started?
  → Read: MYSQL_WORKBENCH_SETUP.md
  → Then: QUICK_START.md
  → Test: Application features
  
Want Full Details?
  → Read: README.md
  → Review: PROJECT_STRUCTURE.md
  → Explore: API_DOCUMENTATION.md

Ready for AWS?
  → Read: AWS_DEPLOYMENT_GUIDE.md
  → Follow: Step-by-step instructions
  → Deploy: To AWS Free Tier

## 📊 USEFUL MYSQL QUERIES

List all databases:
  SHOW DATABASES;

List all tables in restaurant_db:
  USE restaurant_db;
  SHOW TABLES;

View users:
  SELECT * FROM users;

View restaurants:
  SELECT * FROM restaurants;

View reservations:
  SELECT * FROM reservations;

View availability:
  SELECT t.table_number, t.capacity, r.reservation_date_time 
  FROM tables t 
  LEFT JOIN reservations r ON t.id = r.table_id
  ORDER BY t.table_number;

## 🔒 SECURITY NOTES

- Change JWT secret in application.properties (production)
- Never commit passwords to git
- Use environment variables for secrets
- Update CORS origins for production

## 📋 PRODUCTION CHECKLIST

Before deploying to AWS:
- [ ] Change JWT secret
- [ ] Update CORS origins
- [ ] Set proper database password
- [ ] Enable SSL/HTTPS
- [ ] Configure logging properly
- [ ] Set up CloudWatch monitoring
- [ ] Test with AWS RDS instance
- [ ] Document deployment steps

---

📅 Last Updated: December 2024
🎯 Version: 1.0.0
✅ Status: Production Ready
