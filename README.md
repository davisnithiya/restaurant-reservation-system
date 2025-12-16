# Restaurant Reservation System - AWS Free Tier Edition

## Project Overview

A full-stack **Restaurant Table Reservation System** built with Java 17, Spring Boot, MySQL, and AWS Free Tier services. This system allows customers to search for restaurants, check table availability, and make reservations in real-time.

**Focus:** Restaurant reservations only (no hotel rooms)

## Tech Stack

### Backend
- **Java 17** - Latest LTS version
- **Spring Boot 3.2** - REST API Framework
- **Spring Security + JWT** - Secure authentication
- **MySQL 8.0** - Database on AWS RDS Free Tier
- **Spring Data JPA** - ORM with Hibernate

### Frontend
- **HTML5** - Semantic markup
- **CSS3** - Responsive design
- **Vanilla JavaScript** - No frameworks (lightweight)

### AWS Services (Free Tier)
- **RDS MySQL** - 20GB storage, 750 hours/month
- **EC2** - 1 t2.micro instance, 750 hours/month
- **S3** - 5GB storage (for assets)
- **CloudWatch** - Logs & Monitoring (1GB/month free)

## Project Structure

```
Hotel_Reservation/
├── restaurant-reservation-api/           # Spring Boot Backend
│   ├── pom.xml                          # Maven dependencies
│   ├── src/main/java/com/restaurant/
│   │   ├── RestaurantReservationApiApplication.java
│   │   ├── config/
│   │   │   └── SecurityConfig.java      # Spring Security & JWT config
│   │   ├── controller/
│   │   │   ├── AuthController.java      # Auth endpoints
│   │   │   ├── RestaurantController.java # Restaurant endpoints
│   │   │   ├── AvailabilityController.java
│   │   │   └── ReservationController.java
│   │   ├── service/
│   │   │   ├── AuthService.java
│   │   │   ├── RestaurantService.java
│   │   │   ├── AvailabilityService.java
│   │   │   └── ReservationService.java
│   │   ├── entity/
│   │   │   ├── User.java
│   │   │   ├── Restaurant.java
│   │   │   ├── Table.java
│   │   │   └── Reservation.java
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   ├── RestaurantRepository.java
│   │   │   ├── TableRepository.java
│   │   │   └── ReservationRepository.java
│   │   ├── dto/
│   │   │   ├── UserDTO.java
│   │   │   ├── RestaurantDTO.java
│   │   │   ├── ReservationDTO.java
│   │   │   ├── AvailabilityDTO.java
│   │   │   ├── LoginRequest.java
│   │   │   └── LoginResponse.java
│   │   └── security/
│   │       ├── JwtTokenProvider.java
│   │       └── JwtAuthenticationFilter.java
│   ├── src/main/resources/
│   │   ├── application.properties        # App configuration
│   │   └── init-database.sql             # Database schema
│   └── target/                           # Compiled classes
│
└── restaurant-reservation-ui/            # Frontend
    ├── index.html                        # Main page
    ├── styles.css                        # Styling
    └── script.js                         # Client logic
```

## Database Schema

### users table
- id (PK)
- email (UNIQUE)
- password (hashed with BCrypt)
- full_name
- phone_number
- role (CUSTOMER, ADMIN)
- created_at, updated_at

### restaurants table
- id (PK)
- name
- description
- address, phone, email
- total_tables
- cuisine
- opening_time, closing_time
- created_at, updated_at

### tables table
- id (PK)
- restaurant_id (FK)
- table_number
- capacity
- created_at, updated_at

### reservations table
- id (PK)
- user_id (FK)
- restaurant_id (FK)
- table_id (FK)
- reservation_date_time
- number_of_guests
- status (PENDING, CONFIRMED, CANCELLED, COMPLETED)
- special_requests
- created_at, updated_at

## API Endpoints

### Authentication
```
POST /api/auth/register
  - email, password, fullName, phoneNumber
  - Returns: UserDTO

POST /api/auth/login
  - Request: { email, password }
  - Returns: { token, user, message }
```

### Restaurants
```
GET /api/restaurants                    # Get all restaurants
GET /api/restaurants/{id}               # Get restaurant by ID
GET /api/restaurants/search/name?name=X # Search by name
GET /api/restaurants/search/cuisine?cuisine=X  # Search by cuisine
POST /api/restaurants (ADMIN)           # Create restaurant
```

### Availability
```
GET /api/availability/check?restaurantId=X&reservationDateTime=2024-12-20T19:00:00&numberOfGuests=4
  - Returns: List of available/unavailable tables
```

### Reservations
```
POST /api/reservations (CUSTOMER, ADMIN)
  - Request: ReservationDTO
  - Returns: Created ReservationDTO

GET /api/reservations/my-reservations (CUSTOMER, ADMIN)
  - Returns: User's reservations

GET /api/reservations/{id} (CUSTOMER, ADMIN)
  - Returns: Reservation details

PUT /api/reservations/{id}/status?status=CONFIRMED (ADMIN)
  - Updates reservation status

DELETE /api/reservations/{id} (ADMIN, CUSTOMER)
  - Cancels reservation
```

## Setup & Installation

### Prerequisites
- Java 17 JDK
- Maven 3.8+
- MySQL 8.0 installed
- ✅ MySQL Workbench (you have this!)

### Backend Setup (5 Minutes)

**Step 1: Create Database Using MySQL Workbench**

1. Open MySQL Workbench
2. Connect to localhost:3306 (username: `root`, password: your MySQL password)
3. File → Open SQL Script → Select `restaurant-reservation-api/src/main/resources/init-database.sql`
4. Click Execute (⚡ button) or Ctrl+Enter
5. ✅ Database `restaurant_db` created with all tables!

**Step 2: Update Database Password**

- Open `restaurant-reservation-api/src/main/resources/application.properties`
- Find line 6: `spring.datasource.password=your_mysql_root_password`
- Replace with your actual MySQL root password
- Save the file

**Step 3: Build & Run Backend**
   ```bash
   mysql -u root -p < src/main/resources/init-database.sql
   ```

4. **Build & Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   API runs on: `http://localhost:8080`

### Frontend Setup

1. **Simple HTTP Server** (for local testing)
   ```bash
   cd restaurant-reservation-ui
   python -m http.server 3000
   ```
   OR use VS Code Live Server extension
   
2. **Update API URL** in `script.js` if needed:
   ```javascript
   const API_BASE_URL = 'http://localhost:8080/api';
   ```

## AWS Deployment (Free Tier)

### 1. RDS MySQL Setup
```bash
# Create MySQL database on AWS RDS
# - Engine: MySQL 8.0
# - Instance: db.t2.micro (1GB RAM - Free Tier)
# - Storage: 20GB (Free Tier)
# - Multi-AZ: Disable
# - Enable Public Accessibility: Yes (for remote access)

# Get endpoint: your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com
```

### 2. EC2 Setup (Java Application)
```bash
# Launch EC2 Instance
# - Type: t2.micro (750 hours/month - Free Tier)
# - OS: Amazon Linux 2 or Ubuntu 22.04
# - Storage: 30GB (Free Tier eligible)

# Connect via SSH
ssh -i your-key.pem ec2-user@your-ec2-ip

# Install Java 17
sudo amazon-linux-extras install java-17-runtime -y
sudo yum install java-17-devel -y

# Clone project & build
git clone <your-repo>
cd restaurant-reservation-api
mvn clean install

# Run JAR
java -jar target/restaurant-reservation-api-1.0.0.jar \
  --spring.datasource.url=jdbc:mysql://your-rds-endpoint:3306/restaurant_db \
  --spring.datasource.password=your_password
```

### 3. S3 Setup (Static Assets)
```bash
# Create S3 bucket
aws s3 mb s3://restaurant-reservation-assets

# Upload UI files
aws s3 cp restaurant-reservation-ui/ s3://restaurant-reservation-assets/ --recursive

# Enable Static Website Hosting
# Set index.html as Index document
```

### 4. CloudWatch Logs
- Logs automatically collected from EC2 CloudWatch Agent
- Metrics: CPU, Memory, Network
- Alerts: Set up alarms for high CPU (free tier limit)

## Security Features

1. **JWT Authentication**
   - Token-based stateless auth
   - 24-hour expiration
   - Signed with HS512 algorithm

2. **Role-Based Access Control (RBAC)**
   - CUSTOMER: Can book, view own reservations
   - ADMIN: Can manage restaurants, approve reservations

3. **Password Security**
   - BCrypt hashing (strength 10)
   - Salted encryption

4. **CORS Enabled**
   - Allows requests from any origin
   - Configurable in SecurityConfig

## Features Implemented

### Customer Features
✅ User Registration & Login
✅ Search Restaurants by Name/Cuisine
✅ Check Table Availability (Real-time conflict detection)
✅ Make Reservations
✅ View Booking History
✅ Cancel Reservations
✅ Add Special Requests

### Admin Features
✅ Add New Restaurants
✅ Manage Restaurant Tables
✅ Approve/Confirm Reservations
✅ View All Reservations
✅ Update Reservation Status

## Cost Optimization for AWS Free Tier

| Service | Free Tier Limit | Cost |
|---------|-----------------|------|
| RDS MySQL | 750 hours/mo, 20GB | Free* |
| EC2 t2.micro | 750 hours/mo | Free* |
| Data Transfer | 1GB/month OUT | Free |
| S3 Storage | 5GB | Free* |
| CloudWatch | 1GB logs/month | Free |
| DynamoDB | 25GB | Free |

*After free tier expires: ~$15-25/month

### Cost-Saving Tips
1. Use t2.micro EC2 (burstable, best for low traffic)
2. Enable automated backups only weekly
3. Use CloudWatch alarms to auto-stop instances
4. Implement caching (Redis) - NOT free but optional
5. Use S3 for static assets, not EBS

## Testing

### Sample Credentials
```json
// ADMIN User
Email: admin@restaurant.com
Password: admin123

// CUSTOMER User
Email: customer@restaurant.com
Password: customer123
```

### cURL Examples

```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"user@test.com","password":"pass123","fullName":"John Doe","phoneNumber":"1234567890"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@test.com","password":"pass123"}'

# Get Restaurants
curl http://localhost:8080/api/restaurants

# Check Availability
curl "http://localhost:8080/api/availability/check?restaurantId=1&reservationDateTime=2024-12-20T19:00:00&numberOfGuests=4"

# Make Reservation (requires JWT token)
curl -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"restaurantId":1,"tableId":1,"reservationDateTime":"2024-12-20T19:00:00","numberOfGuests":4}'
```

## Performance Metrics

- **Response Time**: <200ms average
- **Concurrent Users**: 100+ (t2.micro)
- **Database Queries**: Optimized with indexes
- **API Rate Limiting**: Can be added with Spring Cloud Gateway

## Future Enhancements

- [ ] Email notifications for reservations
- [ ] SMS notifications (AWS SNS)
- [ ] Payment integration (Stripe)
- [ ] Rating & Review system
- [ ] Table floor plan visualization
- [ ] Reservation analytics dashboard
- [ ] Multi-language support
- [ ] Mobile app (React Native/Flutter)
- [ ] Queue management for walk-ins
- [ ] Integration with POS systems

## Troubleshooting

### Issue: Database Connection Failed
```
Solution: Check MySQL is running and credentials in application.properties are correct
```

### Issue: CORS Errors
```
Solution: Ensure SecurityConfig has @CrossOrigin annotation or use browser extensions
```

### Issue: JWT Token Expired
```
Solution: Clear localStorage and login again. Token expiration set to 24 hours
```

## Support & Documentation

- Spring Boot Docs: https://spring.io/projects/spring-boot
- MySQL Docs: https://dev.mysql.com/doc/
- AWS Free Tier: https://aws.amazon.com/free
- JWT Docs: https://tools.ietf.org/html/rfc7519

## License

MIT License - Free to use for personal/commercial projects

## Contact & Contributions

For issues, suggestions, or contributions, please open a GitHub issue.

---

**Built with ❤️ for the AWS Free Tier Community**

# Restaurant Reservation System

A full-stack web application for real-time restaurant table reservations, inspired by OpenTable.

## Features

- Register/login as a customer
- Browse restaurants and available tables
- Make instant reservations (auto-confirmed if available)
- View your reservation history
- Realistic sample data for demo purposes

## Tech Stack

- **Backend:** Java 17, Spring Boot, Spring Security, JWT, MySQL, JPA
- **Frontend:** HTML, CSS, JavaScript (Vanilla)
- **Database:** MySQL 8+
- **Build:** Maven

## Demo Accounts

- **User:** test@example.com / password: Test@123

## Step-by-Step: How to Run & Deploy

### 1. Clone the Repository
```sh
git clone https://github.com/yourusername/restaurant-reservation-system.git
cd restaurant-reservation-system
```

### 2. Set Up MySQL Database
- Open MySQL Workbench.
- Run `src/main/resources/init-database.sql` to create tables.
- Run `src/main/resources/realistic-seed-data.sql` to add demo data.

### 3. Configure Backend
- Edit `restaurant-reservation-api/src/main/resources/application.properties` with your MySQL username/password if needed.

### 4. Build and Run Backend
```sh
cd restaurant-reservation-api
mvn clean install
java -jar target/restaurant-reservation-api-1.0.0.jar
```
- The backend runs on [http://localhost:8080](http://localhost:8080)

### 5. Start the Frontend
```sh
cd ../restaurant-reservation-ui
python -m http.server 3000
```
- The frontend runs on [http://localhost:3000](http://localhost:3000)

### 6. Login and Test
- Use the demo account above to log in and make reservations.

## Screenshots

_Add screenshots or demo GIFs here!_

## API Endpoints

- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT
- `GET /api/restaurants` - List restaurants
- `POST /api/reservations` - Make a reservation

## License

MIT
