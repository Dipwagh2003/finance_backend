# Render Deployment Guide - Finance Backend API

## Prerequisites
- Docker image pushed to Docker Hub or container registry
- Render account (https://render.com)
- MongoDB database service (can use MongoDB Atlas or external MongoDB)

## Step-by-Step Deployment to Render

### Option 1: Using Docker Image (Recommended)

#### 1. Build and Push Docker Image

```bash
# Build the Docker image
docker build -t yourusername/finance-backend:latest .

# Login to Docker Hub
docker login

# Push the image
docker push yourusername/finance-backend:latest
```

#### 2. Create a New Web Service on Render

1. Log in to https://render.com
2. Click "New +" → "Web Service"
3. Select "Docker" as the build method
4. Choose "Public Image Registry"
5. Enter your Docker image: `yourusername/finance-backend:latest`

#### 3. Configure Environment Variables

In the Render dashboard, add these environment variables:

```
MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/finance_db
MONGODB_DATABASE=finance_db
PORT=8080
SECURITY_USER=your_admin_user
SECURITY_PASSWORD=your_admin_password
```

For MongoDB, you can:
- Use MongoDB Atlas (cloud): `mongodb+srv://username:password@cluster.mongodb.net/finance_db`
- Use Render's MongoDB service (if available)
- Use any managed MongoDB hosting service

#### 4. Deploy

1. Click "Create Web Service"
2. Wait for deployment to complete
3. Access your API at: `https://your-service-name.onrender.com`

### Option 2: Deploy from GitHub Repository

1. Connect your GitHub repository to Render
2. Select "Native" environment
3. Build command: `mvn clean package`
4. Start command: `java -jar target/finance-backe-0.0.1-SNAPSHOT.jar`
5. Set the same environment variables as above

## Database Setup

### Option A: Use MongoDB Atlas (Recommended for Production)
1. Create account at https://cloud.mongodb.com
2. Create a cluster (free tier available)
3. Create database user and whitelist IP (0.0.0.0/0 for Render)
4. Get connection string: `mongodb+srv://username:password@cluster.mongodb.net/finance_db`

### Option B: Use Render MongoDB (if available)
- Check if Render offers MongoDB service
- Use the provided connection string

### Option C: Use Other MongoDB Hosting
- Services like DigitalOcean, AWS DocumentDB, etc.
- Update MONGODB_URI environment variable with your host

## Important Security Notes

⚠️ **Before Production Deployment:**

1. Change default credentials (SECURITY_USER and SECURITY_PASSWORD)
2. Enable HTTPS (Render does this automatically)
3. Update Spring Security configuration for production
4. Implement proper authentication/authorization (consider JWT)
5. Add rate limiting
6. Use strong database passwords
7. Implement CORS properly for frontend access
8. Enable MongoDB authentication and SSL

## Local Testing with Docker

```bash
# Build locally
docker build -t finance-backend:latest .

# Run with docker-compose (includes MongoDB)
docker-compose up

# Access at http://localhost:8080/swagger-ui.html
```

## Troubleshooting

### Check logs on Render:
1. Go to your service dashboard
2. Click "Logs" tab to view real-time logs

### Common Issues:

**Port binding error:**
- Ensure PORT environment variable is set to 8080

**MongoDB connection failed:**
- Verify MONGODB_URI is correct
- Check if MongoDB service is accessible from Render's network
- Ensure database user has proper permissions
- For Atlas: Check IP whitelist includes 0.0.0.0/0

**Swagger not loading:**
- Verify the application is running
- Check that `/swagger-ui.html` and `/v3/api-docs` are accessible

## Auto-Deploy from GitHub

1. Connect GitHub repo to Render
2. Enable "Auto-deploy" to deploy on every push to main branch
3. Set build and start commands

## Cost Optimization

- Use Render's free tier for testing (512MB RAM)
- Scale up only when needed
- Consider database instance sizing based on usage
- MongoDB Atlas free tier: 512MB storage

## Environment Variables Summary

| Variable | Description | Example |
|----------|-------------|---------|
| MONGODB_URI | MongoDB connection string | mongodb+srv://user:pass@cluster.mongodb.net/db |
| MONGODB_DATABASE | Database name | finance_db |
| PORT | Application port | 8080 |
| SECURITY_USER | Admin username | admin |
| SECURITY_PASSWORD | Admin password | changeme |

## Verify Deployment

Test your endpoints:

```bash
# Swagger UI Documentation
https://your-service-name.onrender.com/swagger-ui.html

# API Docs (OpenAPI 3.0)
https://your-service-name.onrender.com/v3/api-docs

# Health Check
curl https://your-service-name.onrender.com/health
```

## MongoDB vs MySQL Migration Notes

- **ID Types**: Changed from `Long` to `String` (MongoDB ObjectId)
- **Queries**: Converted JPQL to MongoDB queries
- **Specifications**: Updated to use MongoDB Criteria API
- **No Foreign Keys**: MongoDB doesn't enforce foreign key constraints
- **Embedded Documents**: Consider embedding related data instead of references

1. Click "Create Web Service"
2. Wait for deployment to complete
3. Access your API at: `https://your-service-name.onrender.com`

### Verify Deployment

Test your endpoints:

```bash
# Swagger UI Documentation
https://your-service-name.onrender.com/swagger-ui.html

# API Docs (OpenAPI 3.0)
https://your-service-name.onrender.com/v3/api-docs

# Health Check
curl https://your-service-name.onrender.com/health
```

## Option 2: Deploy from GitHub Repository

1. Connect your GitHub repository to Render
2. Select "Native" environment 
3. Build command: `mvn clean package`
4. Start command: `java -jar target/finance-backe-0.0.1-SNAPSHOT.jar`
5. Set the same environment variables as above

## Database Setup

### Option A: Use Render PostgreSQL (requires code changes)
- Add PostgreSQL driver to pom.xml
- Update Hibernate dialect in application.properties

### Option B: Use External MySQL Service
- Services like Clever Cloud, AWS RDS, or any managed MySQL hosting
- Update DB_URL environment variable with your host

## Important Security Notes

⚠️ **Before Production Deployment:**

1. Change default credentials (SECURITY_USER and DB_PASSWORD)
2. Enable HTTPS (Render does this automatically)
3. Update Spring Security configuration for production
4. Implement proper authentication/authorization (consider JWT)
5. Add rate limiting
6. Use strong database passwords
7. Implement CORS properly for frontend access

## Local Testing with Docker

```bash
# Build locally
docker build -t finance-backend:latest .

# Run with docker-compose (includes MySQL)
docker-compose up

# Access at http://localhost:8080/swagger-ui.html
```

## Troubleshooting

### Check logs on Render:
1. Go to your service dashboard
2. Click "Logs" tab to view real-time logs

### Common Issues:

**Port binding error:**
- Ensure PORT environment variable is set to 8080

**Database connection failed:**
- Verify DB_URL, DB_USER, and DB_PASSWORD are correct
- Check if MySQL service is accessible from Render's network

**Swagger not loading:**
- Verify the application is running
- Check that `/swagger-ui.html` and `/v3/api-docs` are accessible

## Auto-Deploy from GitHub

1. Connect GitHub repo to Render
2. Enable "Auto-deploy" to deploy on every push to main branch
3. Set build and start commands

## Cost Optimization

- Use Render's free tier for testing (512MB RAM)
- Scale up only when needed
- Consider database instance sizing based on usage
