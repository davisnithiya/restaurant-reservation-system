# Environment Configuration

## Local Development (.env.local)

Create a `.env.local` file in `restaurant-reservation-api/`:

```properties
# Database Configuration
DB_HOST=localhost
DB_PORT=3306
DB_NAME=restaurant_db
DB_USER=root
DB_PASSWORD=your_mysql_password

# JWT Configuration
JWT_SECRET=your_super_secret_jwt_key_min_32_characters_long_for_local_development

# Server Configuration
SERVER_PORT=8080

# Logging
LOG_LEVEL=DEBUG
```

## Production (AWS)

### Environment Variables for EC2

```bash
# Database (AWS RDS)
export DB_HOST=your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com
export DB_PORT=3306
export DB_NAME=restaurant_db
export DB_USER=admin
export DB_PASSWORD=your_secure_rds_password

# JWT (Generate strong secret)
export JWT_SECRET=$(openssl rand -base64 32)

# Server
export SERVER_PORT=8080

# AWS Services
export AWS_REGION=us-east-1
export AWS_S3_BUCKET=restaurant-reservation-assets

# Logging
export LOG_LEVEL=INFO
export SPRING_PROFILES_ACTIVE=prod
```

## Generate Secure JWT Secret

```bash
# Option 1: OpenSSL (Linux/macOS)
openssl rand -base64 32

# Option 2: Python
python -c "import secrets; print(secrets.token_urlsafe(32))"

# Option 3: Java
echo $(od -An -tx1 /dev/urandom | head -c 32)

# Example Output:
# OuPxGkN8zQ3aB5mCdF7hJeRwStU9vWxYzAbc1234567=
```

## Application Profiles

### Development Profile (application-dev.properties)

```properties
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.com.restaurant=DEBUG
logging.level.org.springframework.web=DEBUG
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```

### Production Profile (application-prod.properties)

```properties
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.generate_statistics=false
logging.level.root=INFO
logging.level.com.restaurant=INFO
server.compression.enabled=true
server.compression.min-response-size=1024
```

## AWS Secrets Manager Integration

Store sensitive data securely using AWS Secrets Manager:

```bash
# Create secret in AWS Secrets Manager
aws secretsmanager create-secret \
  --name restaurant-db-credentials \
  --secret-string '{
    "username": "admin",
    "password": "your-secure-password",
    "host": "restaurant-db.c9akciq32.us-east-1.rds.amazonaws.com",
    "port": 3306,
    "dbname": "restaurant_db"
  }'

# Retrieve secret
aws secretsmanager get-secret-value \
  --secret-id restaurant-db-credentials
```

## Docker Compose (Optional Local Setup)

Create `docker-compose.yml` in project root:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root_password
      MYSQL_DATABASE: restaurant_db
      MYSQL_USER: app_user
      MYSQL_PASSWORD: app_password
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
      - ./restaurant-reservation-api/src/main/resources/init-database.sql:/docker-entrypoint-initdb.d/init.sql
    healthcheck:
      test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
      interval: 10s
      timeout: 5s
      retries: 5

  app:
    build: ./restaurant-reservation-api
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/restaurant_db
      SPRING_DATASOURCE_USERNAME: app_user
      SPRING_DATASOURCE_PASSWORD: app_password
      APP_JWT_SECRET: your-super-secret-jwt-key-for-development
    ports:
      - "8080:8080"
    depends_on:
      mysql:
        condition: service_healthy

volumes:
  mysql_data:
```

Run with:
```bash
docker-compose up -d
```

## GitHub Secrets (For CI/CD)

Add these to GitHub repository secrets:

```
AWS_ACCESS_KEY_ID=your_access_key
AWS_SECRET_ACCESS_KEY=your_secret_key
AWS_REGION=us-east-1
DB_HOST=your-db-endpoint
DB_PASSWORD=your_db_password
JWT_SECRET=your_jwt_secret
```

## Configuration Hierarchy

Spring Boot loads properties in this order (highest priority first):

1. Command-line arguments
2. Environment variables
3. `application-{profile}.properties`
4. `application.properties`
5. Default values in code

Example with all levels:

```bash
# Command line (highest priority)
java -jar app.jar \
  --spring.datasource.password=cli-password \
  --spring.profiles.active=prod

# Environment variable (medium priority)
export SPRING_DATASOURCE_PASSWORD=env-password

# application-prod.properties
spring.datasource.password=file-password

# application.properties (lowest priority)
spring.datasource.password=default-password
```

Result: Uses `cli-password` (command line wins)

## Security Best Practices

### Never Commit Secrets
```bash
# Add to .gitignore
echo ".env" >> .gitignore
echo ".env.local" >> .gitignore
echo "application-secrets.properties" >> .gitignore
```

### Use Environment Variables Instead
```bash
# Instead of hardcoding in properties file
spring.datasource.password=${DB_PASSWORD}
app.jwt.secret=${JWT_SECRET}
```

### Rotate Credentials Regularly
- Change RDS password every 90 days
- Regenerate JWT secret annually
- Rotate AWS access keys quarterly

### Encrypt Data in Transit
```properties
spring.datasource.url=jdbc:mysql://host:3306/db?useSSL=true&serverTimezone=UTC
```

## Monitoring & Logging

### Configure CloudWatch Logs
```xml
<!-- In pom.xml -->
<dependency>
    <groupId>software.amazon.awslogs</groupId>
    <artifactId>awslogs-logback-appender</artifactId>
    <version>1.4.0</version>
</dependency>
```

### Logback Configuration (logback-spring.xml)
```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <springProfile name="prod">
        <appender name="CLOUDWATCH" class="com.amazonaws.logging.CloudWatchAppender">
            <logGroupName>restaurant-api-logs</logGroupName>
            <logStreamName>${HOSTNAME}</logStreamName>
            <awsRegion>us-east-1</awsRegion>
            <layout class="ch.qos.logback.classic.PatternLayout">
                <pattern>%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n</pattern>
            </layout>
        </appender>
        <root level="INFO">
            <appender-ref ref="CLOUDWATCH"/>
        </root>
    </springProfile>
</configuration>
```

---

## Quick Reference

| Env | DB | API | JWT Secret | Logs |
|-----|----|----|---------|------|
| Local | localhost | http://localhost:8080 | test-secret-key | DEBUG |
| Dev | AWS RDS | http://dev-ip:8080 | generated | DEBUG |
| Prod | AWS RDS | https://api.example.com | generated | INFO |

---

**For AWS deployment, always use Secrets Manager instead of environment variables for sensitive data.**
