# API Documentation - Restaurant Reservation System

## Base URL
- **Local**: `http://localhost:8080`
- **Production**: `http://your-ec2-ip:8080` (or custom domain)

## Authentication
Most endpoints require JWT token in the `Authorization` header:
```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

## Endpoints Reference

### 1. Authentication Endpoints

#### Register User
```
POST /api/auth/register
Content-Type: application/x-www-form-urlencoded

Parameters:
  email (required) - User email address
  password (required) - User password (min 8 chars recommended)
  fullName (required) - User's full name
  phoneNumber (required) - Contact phone number

Response 201:
{
  "id": 1,
  "email": "user@example.com",
  "fullName": "John Doe",
  "phoneNumber": "1234567890",
  "role": "CUSTOMER"
}

Example:
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=john@example.com&password=Pass@123&fullName=John Doe&phoneNumber=5551234567"
```

#### Login User
```
POST /api/auth/login
Content-Type: application/json

Request Body:
{
  "email": "user@example.com",
  "password": "password123"
}

Response 200:
{
  "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "email": "user@example.com",
    "fullName": "John Doe",
    "phoneNumber": "1234567890",
    "role": "CUSTOMER"
  },
  "message": "Login successful"
}

Response 401:
{
  "error": "Invalid password"
}

Example:
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"Pass@123"}'
```

---

### 2. Restaurant Endpoints

#### Get All Restaurants
```
GET /api/restaurants
No authentication required

Response 200:
[
  {
    "id": 1,
    "name": "Pizza Palace",
    "description": "Authentic Italian pizza restaurant",
    "address": "123 Main St",
    "phone": "555-0001",
    "email": "info@pizzapalace.com",
    "totalTables": 10,
    "cuisine": "Italian",
    "openingTime": "11:00",
    "closingTime": "23:00"
  },
  ...
]

Example:
curl http://localhost:8080/api/restaurants
```

#### Get Restaurant by ID
```
GET /api/restaurants/{id}
No authentication required

Response 200:
{
  "id": 1,
  "name": "Pizza Palace",
  "description": "Authentic Italian pizza restaurant",
  "address": "123 Main St",
  "phone": "555-0001",
  "email": "info@pizzapalace.com",
  "totalTables": 10,
  "cuisine": "Italian",
  "openingTime": "11:00",
  "closingTime": "23:00"
}

Response 404: Restaurant not found

Example:
curl http://localhost:8080/api/restaurants/1
```

#### Search Restaurants by Name
```
GET /api/restaurants/search/name?name=SEARCH_TERM
No authentication required

Query Parameters:
  name (required) - Search term (case-insensitive)

Response 200: Array of matching restaurants

Example:
curl "http://localhost:8080/api/restaurants/search/name?name=Pizza"

Returns restaurants with "Pizza" in their name
```

#### Search Restaurants by Cuisine
```
GET /api/restaurants/search/cuisine?cuisine=CUISINE_TYPE
No authentication required

Query Parameters:
  cuisine (required) - Cuisine type (case-insensitive)

Response 200: Array of restaurants with matching cuisine

Example:
curl "http://localhost:8080/api/restaurants/search/cuisine?cuisine=Italian"
```

#### Create Restaurant (Admin Only)
```
POST /api/restaurants
Content-Type: application/json
Authorization: Bearer ADMIN_TOKEN

Request Body:
{
  "name": "New Restaurant",
  "description": "Restaurant description",
  "address": "Street Address",
  "phone": "555-XXXX",
  "email": "contact@restaurant.com",
  "totalTables": 15,
  "cuisine": "Italian",
  "openingTime": "11:00",
  "closingTime": "23:00"
}

Response 201: Created restaurant

Example:
curl -X POST http://localhost:8080/api/restaurants \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{"name":"New Italian","description":"New restaurant","address":"456 Oak St","phone":"555-0005","email":"new@restaurant.com","totalTables":12,"cuisine":"Italian","openingTime":"11:00","closingTime":"23:00"}'
```

---

### 3. Availability Endpoints

#### Check Table Availability
```
GET /api/availability/check?restaurantId=ID&reservationDateTime=DATETIME&numberOfGuests=NUM
No authentication required

Query Parameters:
  restaurantId (required) - Restaurant ID
  reservationDateTime (required) - ISO format datetime (2024-12-20T19:00:00)
  numberOfGuests (required) - Number of guests

Response 200:
[
  {
    "tableId": 1,
    "capacity": 2,
    "tableNumber": "T1",
    "available": true
  },
  {
    "tableId": 2,
    "capacity": 2,
    "tableNumber": "T2",
    "available": false
  },
  {
    "tableId": 3,
    "capacity": 4,
    "tableNumber": "T3",
    "available": true
  }
]

Note: Assumes 2-hour reservation duration

Example:
curl "http://localhost:8080/api/availability/check?restaurantId=1&reservationDateTime=2024-12-20T19:00:00&numberOfGuests=4"
```

---

### 4. Reservation Endpoints

#### Create Reservation
```
POST /api/reservations
Content-Type: application/json
Authorization: Bearer CUSTOMER_TOKEN (CUSTOMER or ADMIN)

Request Body:
{
  "restaurantId": 1,
  "tableId": 3,
  "reservationDateTime": "2024-12-20T19:00:00",
  "numberOfGuests": 4,
  "specialRequests": "Window seat if possible"
}

Response 201:
{
  "id": 101,
  "userId": 1,
  "restaurantId": 1,
  "tableId": 3,
  "reservationDateTime": "2024-12-20T19:00:00",
  "numberOfGuests": 4,
  "status": "PENDING",
  "specialRequests": "Window seat if possible",
  "restaurant": { ... }
}

Response 400: Table not available

Example:
curl -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "restaurantId": 1,
    "tableId": 3,
    "reservationDateTime": "2024-12-20T19:00:00",
    "numberOfGuests": 4,
    "specialRequests": "High chair needed"
  }'
```

#### Get User's Reservations
```
GET /api/reservations/my-reservations
Authorization: Bearer CUSTOMER_TOKEN (CUSTOMER or ADMIN)

Response 200: Array of user's reservations
[
  {
    "id": 101,
    "userId": 1,
    "restaurantId": 1,
    "tableId": 3,
    "reservationDateTime": "2024-12-20T19:00:00",
    "numberOfGuests": 4,
    "status": "PENDING",
    "specialRequests": "Window seat"
  },
  ...
]

Example:
curl http://localhost:8080/api/reservations/my-reservations \
  -H "Authorization: Bearer YOUR_TOKEN"
```

#### Get Reservation by ID
```
GET /api/reservations/{id}
Authorization: Bearer CUSTOMER_TOKEN (CUSTOMER or ADMIN)

Response 200: Reservation details

Example:
curl http://localhost:8080/api/reservations/101 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

#### Update Reservation Status (Admin Only)
```
PUT /api/reservations/{id}/status?status=NEW_STATUS
Authorization: Bearer ADMIN_TOKEN

Query Parameters:
  status (required) - One of: PENDING, CONFIRMED, CANCELLED, COMPLETED

Response 200: Updated reservation

Valid Status Transitions:
  PENDING → CONFIRMED (approve reservation)
  CONFIRMED → COMPLETED (after reservation time)
  Any → CANCELLED (cancel reservation)

Example:
curl -X PUT "http://localhost:8080/api/reservations/101/status?status=CONFIRMED" \
  -H "Authorization: Bearer ADMIN_TOKEN"
```

#### Cancel Reservation
```
DELETE /api/reservations/{id}
Authorization: Bearer CUSTOMER_TOKEN or ADMIN_TOKEN

Response 204: No content (success)

Note: Sets status to CANCELLED

Example:
curl -X DELETE http://localhost:8080/api/reservations/101 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## HTTP Status Codes

| Code | Meaning | Usage |
|------|---------|-------|
| 200 | OK | Successful GET/PUT request |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Missing/invalid parameters |
| 401 | Unauthorized | Missing/invalid JWT token |
| 403 | Forbidden | Insufficient permissions (role) |
| 404 | Not Found | Resource doesn't exist |
| 500 | Internal Error | Server error |

---

## Error Responses

```json
{
  "timestamp": "2024-12-20T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Table is not available for the selected time",
  "path": "/api/reservations"
}
```

---

## Rate Limiting (Optional Implementation)

Currently, NO rate limiting is implemented. For production, add:

```xml
<!-- Add to pom.xml -->
<dependency>
    <groupId>io.github.bucket4j</groupId>
    <artifactId>bucket4j-core</artifactId>
    <version>7.6.0</version>
</dependency>
```

---

## CORS Headers

```
Access-Control-Allow-Origin: *
Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS
Access-Control-Allow-Headers: Content-Type, Authorization
Access-Control-Max-Age: 3600
```

---

## Request/Response Examples

### Complete Flow Example

**1. Register User**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=alice@example.com&password=Secure@123&fullName=Alice Smith&phoneNumber=5559876543"

# Returns: User object with ID 5
```

**2. Login**
```bash
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"alice@example.com","password":"Secure@123"}' | jq -r '.token')

echo $TOKEN  # Save this token for next requests
```

**3. Search Restaurants**
```bash
curl "http://localhost:8080/api/restaurants/search/cuisine?cuisine=Japanese"

# Returns: Array of Japanese restaurants
```

**4. Check Availability**
```bash
curl "http://localhost:8080/api/availability/check?restaurantId=2&reservationDateTime=2024-12-25T19:30:00&numberOfGuests=6"

# Returns: Available and unavailable tables
```

**5. Make Reservation**
```bash
curl -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "restaurantId": 2,
    "tableId": 4,
    "reservationDateTime": "2024-12-25T19:30:00",
    "numberOfGuests": 6,
    "specialRequests": "Celebration dinner - surprise element"
  }'

# Returns: Created reservation with ID
```

**6. View My Reservations**
```bash
curl http://localhost:8080/api/reservations/my-reservations \
  -H "Authorization: Bearer $TOKEN"

# Returns: Array of user's reservations
```

**7. Cancel Reservation**
```bash
curl -X DELETE http://localhost:8080/api/reservations/102 \
  -H "Authorization: Bearer $TOKEN"

# Returns: 204 No Content (success)
```

---

## Testing with Postman

1. **Create New Collection**: "Restaurant Reservation API"
2. **Add Authorization Tab**:
   - Type: Bearer Token
   - Token: `{{jwt_token}}`
3. **Create Variables**:
   - `base_url`: http://localhost:8080
   - `jwt_token`: (set after login)
4. **Import All Endpoints**:
   - Save responses as examples
   - Use pre-request scripts to set tokens

---

## WebSocket Support (Optional Future Feature)

For real-time updates, consider adding:

```java
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(new ReservationWebSocketHandler(), "/ws/reservations")
                .setAllowedOrigins("*");
    }
}
```

---

## GraphQL Alternative (Optional)

Instead of REST, could implement GraphQL:

```graphql
query GetRestaurants {
  restaurants {
    id
    name
    cuisine
    tables {
      capacity
      available
    }
  }
}

mutation MakeReservation($input: ReservationInput!) {
  createReservation(input: $input) {
    id
    status
    restaurant {
      name
    }
  }
}
```

---

## API Versioning (Future)

For future versions, use URL versioning:

```
GET /api/v1/restaurants        # Current version
GET /api/v2/restaurants        # Future version
```

---

## Performance Metrics

Expected performance with AWS Free Tier:

| Endpoint | Response Time | QPS | Notes |
|----------|---------------|-----|-------|
| GET /restaurants | 50ms | 100+ | Cached possible |
| POST /auth/login | 100ms | 50+ | Password hashing |
| GET /availability/check | 150ms | 30+ | Database query |
| POST /reservations | 200ms | 20+ | Complex validation |

---

## Security Considerations

1. **JWT Expiration**: 24 hours (configurable)
2. **HTTPS**: Use in production (enable via CloudFront/ALB)
3. **CORS**: Restrict to specific domains in production
4. **Input Validation**: All inputs validated server-side
5. **SQL Injection**: Protected via JPA/Parameterized queries
6. **XSS**: Responses are JSON (not vulnerable)
7. **CSRF**: Stateless JWT (not vulnerable)

---

## API Changelog

### Version 1.0.0 (Current)
- Initial release
- Basic CRUD operations
- JWT authentication
- Restaurant availability checking

### Future Enhancements (v1.1.0+)
- Email notifications
- Payment processing
- Review/Rating system
- Table seating visualization
- Mobile app API
- Analytics endpoints

---

**For support, check logs with:** `tail -f ~/app.log` (on EC2)
