# AWS Deployment Guide - Restaurant Reservation System

## Overview
This guide walks you through deploying the Restaurant Reservation System to AWS Free Tier with **$0 cost for 12 months**.

## Prerequisites
- AWS Account (Free Tier eligible)
- AWS CLI configured locally
- Java 17 JDK
- Maven 3.8+

---

## Step 1: Setup AWS RDS MySQL Database

### Create RDS Instance
1. Go to AWS Console → RDS → Create Database
2. **Engine**: MySQL 8.0.35 (Community)
3. **Template**: Free tier
4. **DB Instance Identifier**: `restaurant-db`
5. **Master Username**: `admin`
6. **Master Password**: Generate strong password
7. **Instance Class**: `db.t2.micro` (FREE)
8. **Storage**: 20GB (gp2) - FREE
9. **Storage Autoscaling**: Disable
10. **Multi-AZ**: Disable (doubles cost)
11. **Public Accessibility**: YES (for EC2 access)
12. **VPC Security Group**: Create new, Allow inbound port 3306 from EC2
13. **Backup**: 7 days (default)
14. **Monitoring**: Disable (optional)

### Get Connection Details
- Endpoint: `your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com`
- Port: 3306
- Username: admin
- Database: restaurant_db

### Create Database & Load Schema
```bash
# Connect to RDS
mysql -h your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com -u admin -p

# Run inside MySQL shell
CREATE DATABASE restaurant_db;
USE restaurant_db;
-- Paste contents of init-database.sql
```

---

## Step 2: Setup AWS EC2 Instance

### Launch EC2 Instance
1. Go to AWS Console → EC2 → Launch Instance
2. **Name**: `restaurant-api-server`
3. **OS**: Amazon Linux 2 (Free tier eligible)
4. **Instance Type**: `t2.micro` (1 vCPU, 1GB RAM, FREE)
5. **Key Pair**: Create/select `.pem` file
6. **Network**: Default VPC
7. **Security Group**: 
   - Allow SSH (port 22) from YOUR IP only
   - Allow HTTP (port 80) - for ALB
   - Allow HTTPS (port 443) - for ALB
   - Allow port 8080 from anywhere
8. **Storage**: 30GB (default, FREE)

### Connect & Setup Java

```bash
# SSH into EC2
ssh -i your-key.pem ec2-user@your-ec2-public-ip

# Update system
sudo yum update -y

# Install Java 17
sudo yum install java-17-amazon-corretto-devel -y

# Verify Java
java -version

# Install Git
sudo yum install git -y

# Install Maven (optional, for remote builds)
sudo yum install maven -y
```

### Deploy Application

```bash
# Clone repository
git clone <your-repo-url> ~/restaurant-api
cd ~/restaurant-api/restaurant-reservation-api

# Build JAR
mvn clean package -DskipTests

# Create .env file with database credentials
cat > ~/.env << EOF
DB_HOST=your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com
DB_NAME=restaurant_db
DB_USER=admin
DB_PASSWORD=your_password
JWT_SECRET=your_super_secret_jwt_key_min_32_characters_long_for_production
EOF

# Load environment variables
source ~/.env

# Run application
nohup java -jar target/restaurant-reservation-api-1.0.0.jar \
  --server.port=8080 \
  --spring.datasource.url=jdbc:mysql://${DB_HOST}:3306/${DB_NAME} \
  --spring.datasource.username=${DB_USER} \
  --spring.datasource.password=${DB_PASSWORD} \
  --app.jwt.secret=${JWT_SECRET} > ~/app.log 2>&1 &

# Check logs
tail -f ~/app.log
```

### Keep Application Running (Use SystemD)

```bash
# Create systemd service file
sudo tee /etc/systemd/system/restaurant-api.service > /dev/null << EOF
[Unit]
Description=Restaurant Reservation API
After=network.target

[Service]
Type=simple
User=ec2-user
WorkingDirectory=/home/ec2-user/restaurant-api/restaurant-reservation-api
Environment="DB_HOST=your-db-instance.c9akciq32.us-east-1.rds.amazonaws.com"
Environment="DB_NAME=restaurant_db"
Environment="DB_USER=admin"
Environment="DB_PASSWORD=your_password"
Environment="JWT_SECRET=your_super_secret_jwt_key_min_32_characters_long"
ExecStart=/usr/bin/java -jar target/restaurant-reservation-api-1.0.0.jar --server.port=8080 --spring.datasource.url=jdbc:mysql://\${DB_HOST}:3306/\${DB_NAME} --spring.datasource.username=\${DB_USER} --spring.datasource.password=\${DB_PASSWORD} --app.jwt.secret=\${JWT_SECRET}
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

# Enable and start service
sudo systemctl daemon-reload
sudo systemctl enable restaurant-api
sudo systemctl start restaurant-api
sudo systemctl status restaurant-api

# View logs
sudo journalctl -u restaurant-api -f
```

---

## Step 3: Deploy Frontend to S3

### Create S3 Bucket

```bash
# Create bucket (must be globally unique)
aws s3 mb s3://restaurant-reservation-app-YOURNAME

# Enable static website hosting
aws s3api put-bucket-website \
  --bucket restaurant-reservation-app-YOURNAME \
  --website-configuration file:///dev/stdin << EOF
{
  "IndexDocument": {"Suffix": "index.html"},
  "ErrorDocument": {"Key": "index.html"}
}
EOF

# Upload files
aws s3 cp restaurant-reservation-ui/index.html s3://restaurant-reservation-app-YOURNAME/
aws s3 cp restaurant-reservation-ui/styles.css s3://restaurant-reservation-app-YOURNAME/
aws s3 cp restaurant-reservation-ui/script.js s3://restaurant-reservation-app-YOURNAME/

# Make public (for website hosting)
aws s3api put-bucket-acl --bucket restaurant-reservation-app-YOURNAME --acl public-read

aws s3api put-bucket-policy --bucket restaurant-reservation-app-YOURNAME \
  --policy file:///dev/stdin << 'EOF'
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Sid": "PublicReadGetObject",
      "Effect": "Allow",
      "Principal": "*",
      "Action": "s3:GetObject",
      "Resource": "arn:aws:s3:::restaurant-reservation-app-YOURNAME/*"
    }
  ]
}
EOF
```

### Update Frontend API URL

```bash
# Update script.js to point to EC2 API
sed -i "s|const API_BASE_URL = 'http://localhost:8080/api'|const API_BASE_URL = 'http://your-ec2-public-ip:8080/api'|" restaurant-reservation-ui/script.js

# Re-upload
aws s3 cp restaurant-reservation-ui/script.js s3://restaurant-reservation-app-YOURNAME/
```

### Access Frontend
Website URL: `http://restaurant-reservation-app-YOURNAME.s3-website-us-east-1.amazonaws.com`

---

## Step 4: Setup CloudFront (Optional - Free)

### Create CloudFront Distribution

```bash
# CloudFront provides free HTTPS and edge caching
# Go to CloudFront → Create distribution
# - Origin: S3 bucket endpoint
# - Protocol: HTTPS
# - Caching: Enabled (speeds up static assets)
```

---

## Step 5: Configure CORS

Your API is hosted on EC2 (http://your-ec2-ip:8080) and frontend on S3. CORS is already enabled in `SecurityConfig.java`:

```java
@CrossOrigin(origins = "*", maxAge = 3600)
```

For production, restrict to specific domain:
```java
@CrossOrigin(origins = "https://your-domain.com", maxAge = 3600)
```

---

## Step 6: Monitor with CloudWatch

### Enable EC2 Monitoring
```bash
# SSH into EC2
ssh -i your-key.pem ec2-user@your-ec2-public-ip

# Install CloudWatch Agent
wget https://s3.amazonaws.com/amazoncloudwatch-agent/amazon_linux/amd64/latest/amazon-cloudwatch-agent.rpm
sudo rpm -U ./amazon-cloudwatch-agent.rpm

# Configure and start agent
sudo /opt/aws/amazon-cloudwatch-agent/bin/amazon-cloudwatch-agent-ctl \
  -a fetch-config \
  -m ec2 \
  -s
```

### View Logs in CloudWatch

```bash
# Logs appear in CloudWatch Logs under:
# /aws/ec2/restaurant-api
```

---

## Step 7: Custom Domain (Optional)

### Using Route 53
1. Go to Route 53 → Hosted Zones
2. Create zone for your domain (e.g., restaurant.example.com)
3. Create records:
   - **A Record** → Points to EC2 Elastic IP
   - **CNAME** → Points to S3 bucket (optional)

### Using Elastic IP
```bash
# Allocate Elastic IP to EC2 (prevents IP change on restart)
aws ec2 allocate-address --domain vpc
aws ec2 associate-address --instance-id i-xxxxx --allocation-id eipalloc-xxxxx

# Update your DNS records to this IP
```

---

## Cost Summary (12 Months FREE Tier)

| Service | Monthly Cost | Notes |
|---------|--------------|-------|
| RDS MySQL (20GB) | $0 | db.t2.micro free |
| EC2 (t2.micro) | $0 | 750 hours/month |
| S3 Storage (5GB) | $0 | 5GB free |
| Data Transfer | ~$0 | 1GB/month OUT free |
| **TOTAL** | **$0** | First 12 months |

### After 12 Months (Estimated Monthly Cost)
- RDS: ~$20-30
- EC2: ~$10-15
- S3: ~$1
- **Total**: ~$35/month

---

## Optimization Tips

### 1. Enable Caching
- Use CloudFront for static assets
- Add Cache-Control headers in S3

### 2. Database Optimization
- Add indexes (already done in schema)
- Enable query logging only in DEBUG mode
- Use connection pooling (Hikari - default in Spring Boot)

### 3. Auto-Scaling (Advanced)
- Use AWS Lambda for scheduled backups
- Auto-stop EC2 during off-peak hours

### 4. Security
- Use AWS Secrets Manager for credentials
- Enable VPC Security Groups properly
- Use IAM roles instead of access keys

---

## Troubleshooting

### Issue: EC2 Cannot Connect to RDS
```
Solution:
1. Check RDS Security Group allows inbound 3306 from EC2's Security Group
2. Verify database name, username, password
3. Test connection: mysql -h <RDS-ENDPOINT> -u admin -p
```

### Issue: Frontend Shows CORS Error
```
Solution:
1. Verify API_BASE_URL in script.js matches EC2 public IP
2. Check SecurityConfig.java has @CrossOrigin
3. Clear browser cache and try incognito mode
```

### Issue: Application Memory Issues
```
Solution:
1. t2.micro has only 1GB RAM total (including OS)
2. Reduce Xmx: java -Xmx512m -jar ...
3. Monitor with: free -h, top
```

### Issue: High CPU Usage
```
Solution:
1. Check CloudWatch metrics
2. Monitor application logs: tail -f ~/app.log
3. Reduce database queries in ServiceLayer
4. Consider upgrading to t3.small (not free)
```

---

## Maintenance

### Regular Tasks
1. **Weekly**: Monitor logs and metrics
2. **Monthly**: Backup database
3. **Quarterly**: Update Java/MySQL patches
4. **Annually**: Renew SSL certificates (if using)

### Backup RDS Database
```bash
# Automated backups are enabled (7 days retention)
# Manual backup:
aws rds create-db-snapshot \
  --db-instance-identifier restaurant-db \
  --db-snapshot-identifier restaurant-db-backup-$(date +%s)
```

---

## Next Steps

1. ✅ Deploy backend on EC2
2. ✅ Deploy frontend on S3
3. ⬜ Setup domain & SSL (Route 53 + ACM)
4. ⬜ Add email notifications (SES)
5. ⬜ Setup monitoring alerts (SNS)
6. ⬜ Implement payment processing (optional)

---

**Successfully deployed! Access your application at your EC2 IP and S3 URL.**
