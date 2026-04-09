# Quick Start Guide - Finance Backend API

## Local Development

### Prerequisites
- Java 17+
- Maven 3.9+
- MongoDB 7.0+

### Setup & Run

1. **Clone and navigate to project:**
```bash
cd finance-backe
```

2. **Start MongoDB:**
```bash
# Using Docker
docker run -d -p 27017:27017 --name mongodb \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=password \
  -e MONGO_INITDB_DATABASE=finance_db \
  mongo:7.0

# Or install MongoDB locally and create database
```

3. **Update application.properties** (if using different MongoDB connection)

4. **Build and run:**
```bash
mvn clean install
mvn spring-boot:run
```

5. **Access Swagger UI:**
   - Open: http://localhost:8080/swagger-ui.html
   - API Docs: http://localhost:8080/v3/api-docs

---

## Docker Deployment

### Build Docker Image
```bash
docker build -t finance-backend:latest .
```

### Run with Docker Compose (includes MongoDB)
```bash
docker-compose up -d
```

Access at: http://localhost:8080/swagger-ui.html

---

## Render.com Deployment

### Step 1: Push Docker Image to Registry
```bash
docker build -t yourusername/finance-backend:latest .
docker login
docker push yourusername/finance-backend:latest
```

### Step 2: Create Service on Render
1. Visit https://render.com
2. Click "New +" → "Web Service"
3. Select "Docker"
4. Enter image: `yourusername/finance-backend:latest`

### Step 3: Configure Environment
Add these environment variables in Render dashboard:
- `MONGODB_URI`: Your MongoDB connection string
- `MONGODB_DATABASE`: finance_db
- `PORT`: 8080
- `SECURITY_USER`: Admin username

### Step 4: Deploy
Click "Create Web Service" and wait for deployment.

Your API will be available at: `https://your-service-name.onrender.com`

---

## API Endpoints (Examples)

### Authentication
```bash
# Sign Up
POST /auth/signup
{
  "email": "user@example.com",
  "password": "password",
  "name": "John Doe"
}

# Sign In
POST /auth/signin
{
  "email": "user@example.com",
  "password": "password"
}
```

### View Swagger UI for all endpoints
Visit `/swagger-ui.html` after deployment

---

## Troubleshooting

**Docker build fails:**
- Ensure Maven and Java are installed locally
- Check pom.xml dependencies

**MongoDB connection error:**
- Verify MongoDB is running
- Check connection string in application.properties

**Swagger UI not loading:**
- Application may still be starting (wait 10-15 seconds)
- Check logs: `docker-compose logs app`

---

## Security Notes

Before production:
1. Change default passwords
2. Implement JWT authentication
3. Add HTTPS (Render does this automatically)
4. Set proper CORS policies
5. Use environment variables for all secrets
6. Never commit `.env` file to git

---

## Support & Documentation

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Swagger/SpringDoc](https://springdoc.org/)
- [Render Docs](https://render.com/docs)
- [MongoDB Docs](https://docs.mongodb.com/)
