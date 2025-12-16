# Project Structure & File Reference

## Complete File Tree

```
Hotel_Reservation/
│
├── 📄 README.md                              # Main project documentation
├── 📄 QUICK_START.md                         # 5-minute local setup guide  
├── 📄 AWS_DEPLOYMENT_GUIDE.md                # Step-by-step AWS deployment
├── 📄 ENVIRONMENT_CONFIG.md                  # Configuration & secrets management
│
├── 📁 restaurant-reservation-api/            # Spring Boot Backend (Java 17)
│   │
│   ├── 📄 pom.xml                           # Maven dependencies & build config
│   │
│   ├── 📁 src/main/java/com/restaurant/
│   │   │
│   │   ├── RestaurantReservationApiApplication.java  # Main Spring Boot entry point
│   │   │
│   │   ├── 📁 config/
│   │   │   └── SecurityConfig.java          # Spring Security, JWT, CORS config
│   │   │
│   │   ├── 📁 controller/                   # REST API Endpoints
│   │   │   ├── AuthController.java          # Login/Register endpoints
│   │   │   ├── RestaurantController.java    # Restaurant CRUD endpoints
│   │   │   ├── AvailabilityController.java  # Check table availability
│   │   │   └── ReservationController.java   # Reservation management
│   │   │
│   │   ├── 📁 service/                      # Business logic layer
│   │   │   ├── AuthService.java             # User registration & login logic
│   │   │   ├── RestaurantService.java       # Restaurant operations
│   │   │   ├── AvailabilityService.java     # Availability checking logic
│   │   │   └── ReservationService.java      # Reservation operations
│   │   │
│   │   ├── 📁 entity/                       # JPA Entity classes (Database models)
│   │   │   ├── User.java                    # User entity with roles
│   │   │   ├── Restaurant.java              # Restaurant entity
│   │   │   ├── Table.java                   # Table entity
│   │   │   └── Reservation.java             # Reservation entity
│   │   │
│   │   ├── 📁 repository/                   # Spring Data JPA repositories
│   │   │   ├── UserRepository.java          # User CRUD & queries
│   │   │   ├── RestaurantRepository.java    # Restaurant CRUD & queries
│   │   │   ├── TableRepository.java         # Table CRUD & queries
│   │   │   └── ReservationRepository.java   # Reservation CRUD & queries
│   │   │
│   │   ├── 📁 dto/                          # Data Transfer Objects
│   │   │   ├── UserDTO.java                 # User data transfer
│   │   │   ├── RestaurantDTO.java           # Restaurant data transfer
│   │   │   ├── ReservationDTO.java          # Reservation data transfer
│   │   │   ├── AvailabilityDTO.java         # Availability data transfer
│   │   │   ├── LoginRequest.java            # Login request format
│   │   │   └── LoginResponse.java           # Login response format
│   │   │
│   │   └── 📁 security/                     # JWT & Authentication
│   │       ├── JwtTokenProvider.java        # JWT token generation & validation
│   │       └── JwtAuthenticationFilter.java # JWT request filter
│   │
│   └── 📁 src/main/resources/
│       ├── application.properties           # Main config (local development)
│       ├── application-dev.properties       # Development profile (optional)
│       ├── application-prod.properties      # Production profile (optional)
│       └── init-database.sql                # Database schema & sample data
│
├── 📁 restaurant-reservation-ui/            # Frontend (HTML/CSS/JS)
│   │
│   ├── 📄 index.html                        # Main HTML page (Restaurant UI)
│   │   ├── Auth section (Login/Register)
│   │   ├── Search section (Find restaurants)
│   │   ├── Restaurants grid (Display restaurants)
│   │   ├── Booking section (Check availability)
│   │   └── Reservations section (View bookings)
│   │
│   ├── 📄 styles.css                        # Responsive design (CSS3)
│   │   ├── Navbar styling
│   │   ├── Form styling
│   │   ├── Card components
│   │   ├── Grid layouts
│   │   └── Mobile responsiveness
│   │
│   └── 📄 script.js                         # Frontend logic (Vanilla JavaScript)
│       ├── API communication functions
│       ├── Auth handlers (login/register/logout)
│       ├── Restaurant search & display
│       ├── Availability checking
│       ├── Reservation management
│       └── UI event listeners
│
└── 📁 target/                               # Compiled backend (created by Maven)
    ├── classes/                             # Compiled Java classes
    ├── generated-sources/                   # Generated code (annotations)
    └── restaurant-reservation-api-1.0.0.jar # Executable JAR (for deployment)
```

---

## File Descriptions

### Backend Files

#### Core Application
- **RestaurantReservationApiApplication.java**
  - Entry point for Spring Boot application
  - Uses `@SpringBootApplication` annotation
  - Auto-configures Spring based on classpath

#### Controllers (REST Endpoints)
- **AuthController.java**
  - POST `/api/auth/register` - User registration
  - POST `/api/auth/login` - User login with JWT token
  - Returns JWT token for authenticated requests

- **RestaurantController.java**
  - GET `/api/restaurants` - List all restaurants
  - GET `/api/restaurants/{id}` - Get restaurant details
  - GET `/api/restaurants/search/name?name=X` - Search by name
  - GET `/api/restaurants/search/cuisine?cuisine=X` - Filter by cuisine
  - POST `/api/restaurants` - Create new restaurant (admin only)

- **AvailabilityController.java**
  - GET `/api/availability/check` - Check table availability
  - Takes: restaurantId, reservationDateTime, numberOfGuests
  - Returns: List of available/unavailable tables

- **ReservationController.java**
  - POST `/api/reservations` - Create reservation
  - GET `/api/reservations/my-reservations` - User's bookings
  - GET `/api/reservations/{id}` - Reservation details
  - PUT `/api/reservations/{id}/status` - Update status (admin)
  - DELETE `/api/reservations/{id}` - Cancel reservation

#### Services (Business Logic)
- **AuthService.java**
  - `registerUser()` - Creates new user account
  - `login()` - Validates credentials and generates JWT token
  - Uses BCrypt for password hashing

- **RestaurantService.java**
  - `getAllRestaurants()` - Fetches all restaurants
  - `getRestaurantById()` - Fetches specific restaurant
  - `searchByName()` - Text search by restaurant name
  - `searchByCuisine()` - Filter by cuisine type
  - `createRestaurant()` - Adds new restaurant

- **AvailabilityService.java**
  - `checkAvailability()` - Main availability checking logic
  - Queries database for conflicting reservations
  - Returns available tables with capacity matching

- **ReservationService.java**
  - `createReservation()` - Makes new reservation
  - `getUserReservations()` - Lists user's bookings
  - `updateReservationStatus()` - Changes reservation status
  - `cancelReservation()` - Marks reservation as cancelled

#### Entity Models (Database)
- **User.java**
  - id, email, password, fullName, phoneNumber
  - role (CUSTOMER, ADMIN)
  - One-to-many relationship with Reservation

- **Restaurant.java**
  - id, name, description, address, phone, email
  - totalTables, cuisine, openingTime, closingTime
  - One-to-many relationships with Table and Reservation

- **Table.java**
  - id, tableNumber, capacity
  - Belongs to Restaurant (many-to-one)
  - One-to-many relationship with Reservation

- **Reservation.java**
  - id, reservationDateTime, numberOfGuests
  - status (PENDING, CONFIRMED, CANCELLED, COMPLETED)
  - specialRequests, createdAt, updatedAt
  - Relationships: User, Restaurant, Table

#### Repositories (Data Access)
- **UserRepository.java**
  - `findByEmail()` - Find user by email
  - `existsByEmail()` - Check if email exists

- **RestaurantRepository.java**
  - `findByNameContainingIgnoreCase()` - Search restaurants
  - `findByCuisineContainingIgnoreCase()` - Filter by cuisine

- **TableRepository.java**
  - `findByRestaurantId()` - Get tables for restaurant
  - `findByRestaurantIdAndCapacityGreaterThanEqual()` - Find tables with capacity

- **ReservationRepository.java**
  - `findByUserId()` - Get user's reservations
  - `findByRestaurantId()` - Get restaurant's reservations
  - `findConflictingReservations()` - Check for time conflicts

#### DTOs (Data Transfer Objects)
- **UserDTO.java** - Transfer user info without password
- **RestaurantDTO.java** - Transfer restaurant data
- **ReservationDTO.java** - Transfer reservation data
- **AvailabilityDTO.java** - Transfer table availability
- **LoginRequest.java** - Login request format
- **LoginResponse.java** - Login response with token

#### Security
- **SecurityConfig.java**
  - Configures Spring Security
  - Defines URL access rules
  - Sets up JWT filter chain
  - CORS configuration

- **JwtTokenProvider.java**
  - `generateToken()` - Creates JWT token
  - `validateToken()` - Verifies token validity
  - `getEmailFromJwt()` - Extracts email from token
  - `getRoleFromJwt()` - Extracts role from token

- **JwtAuthenticationFilter.java**
  - Extends `OncePerRequestFilter`
  - Intercepts HTTP requests
  - Validates JWT and sets authentication context

#### Configuration
- **pom.xml**
  - Maven project configuration
  - Spring Boot dependencies
  - JWT library (jjwt)
  - MySQL driver
  - AWS SDK for S3 and CloudWatch

- **application.properties**
  - Database URL, username, password
  - JPA/Hibernate configuration
  - JWT secret and expiration
  - AWS region and S3 bucket
  - Logging levels

- **init-database.sql**
  - Creates tables: users, restaurants, tables, reservations
  - Indexes for performance
  - Sample data (3 restaurants + 13 tables)

---

### Frontend Files

#### HTML (index.html)
- Navigation bar with login/logout
- Two main sections:
  1. **Auth Section** - Login/Register forms
  2. **Main Section** - App after login
     - Search & filter restaurants
     - Restaurant grid display
     - Booking & availability checker
     - Reservation management

#### CSS (styles.css)
- **Mobile-first responsive design**
- Breakpoints at 768px
- CSS Grid for layouts
- CSS Custom properties (--colors)
- Smooth transitions & hover effects
- WCAG accessible color contrast

#### JavaScript (script.js)
- **No external dependencies** (Vanilla JS)
- API communication via Fetch API
- JWT token management in localStorage
- DOM manipulation & event handling
- Functions:
  - `setupEventListeners()` - Initialize event handlers
  - `handleLogin()` / `handleRegister()` - Auth handlers
  - `loadRestaurants()` - Fetch restaurants from API
  - `displayRestaurants()` - Render restaurant cards
  - `checkAvailability()` - Call availability endpoint
  - `makeReservation()` - Create reservation
  - `loadMyReservations()` - Display user bookings

---

## Database Schema

### Tables Relationships
```
User (1) ──→ (Many) Reservation
Restaurant (1) ──→ (Many) Table
Restaurant (1) ──→ (Many) Reservation
Table (1) ──→ (Many) Reservation
```

### Indexes (Performance)
```
users.email - UNIQUE (Fast login)
restaurants.name, cuisine - Indexed (Fast search)
tables.restaurant_id - FK indexed
reservations.user_id, restaurant_id, table_id - FK indexed
reservations.reservation_date_time - Indexed (Availability queries)
```

---

## Key Design Patterns

| Pattern | Usage |
|---------|-------|
| **MVC** | Separation of Controllers, Services, Entities |
| **DTO** | Data transfer between layers |
| **Repository** | Data access abstraction |
| **JWT** | Stateless authentication |
| **Filter** | Request interception for auth |
| **CORS** | Cross-origin request handling |

---

## Technology Versions

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 17 LTS | Backend language |
| Spring Boot | 3.2.0 | Web framework |
| Maven | 3.8+ | Build tool |
| MySQL | 8.0 | Database |
| JWT | 0.12.3 | Authentication |
| Bootstrap (CSS) | - | Not used (custom CSS) |
| Node.js | Optional | Frontend testing |

---

## Build & Compile Process

### Maven Lifecycle
1. **Validate** - Check project structure
2. **Compile** - Compile Java sources to target/classes/
3. **Test** - Run unit tests (skipped with -DskipTests)
4. **Package** - Create JAR in target/
5. **Install** - Install JAR to local Maven repository
6. **Deploy** - Deploy to remote repository (AWS)

### Output Artifacts
- **Classes**: `target/classes/` - Compiled Java classes
- **JAR**: `target/restaurant-reservation-api-1.0.0.jar` - Executable JAR
- **Reports**: `target/site/` - Maven reports (optional)

---

## Configuration Files Checklist

```
✅ pom.xml - Maven configuration with all dependencies
✅ application.properties - Local dev configuration
✅ application-dev.properties - Development profile
✅ application-prod.properties - Production profile
✅ init-database.sql - Database schema and sample data
✅ logback-spring.xml - Logging configuration (optional)
```

---

**For detailed information on any file, open it directly and check the comments and code structure.**
