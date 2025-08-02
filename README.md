# Simple Signin & Signup Applications

This repository contains two complete implementations of a simple authentication system:

1. **Node.js + Express.js** implementation
2. **Java + Spring Boot** implementation

Both applications provide the same functionality with modern web technologies and best practices.

## 🚀 Features

- **User Registration** - Sign up with name, email, and password
- **User Authentication** - Sign in with email and password
- **JWT Token Authentication** - Secure token-based authentication
- **Password Hashing** - Secure password storage with bcrypt/BCrypt
- **Protected Routes** - Authentication-required endpoints
- **Responsive Web Interface** - Modern, mobile-friendly UI
- **RESTful API Design** - Clean and consistent API endpoints

## 📁 Project Structure

```
wip/
├── nodejs-auth/           # Node.js + Express implementation
│   ├── server.js          # Main server file
│   ├── package.json       # Dependencies and scripts
│   ├── .env              # Environment variables
│   ├── public/
│   │   └── index.html    # Frontend interface
│   └── README.md         # Node.js specific documentation
│
├── java-auth/            # Java + Spring Boot implementation
│   ├── pom.xml           # Maven configuration
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/auth/
│   │       │   ├── JavaAuthApplication.java
│   │       │   ├── config/       # Security configuration
│   │       │   ├── controller/   # REST controllers
│   │       │   ├── dto/          # Data transfer objects
│   │       │   ├── model/        # User model
│   │       │   └── service/      # Business logic services
│   │       └── resources/
│   │           ├── application.properties
│   │           └── static/
│   │               └── index.html
│   └── README.md         # Java specific documentation
│
└── README.md            # This file
```

## 🛠️ Technology Comparison

| Feature | Node.js Implementation | Java Implementation |
|---------|----------------------|-------------------|
| **Language** | JavaScript | Java 17 |
| **Framework** | Express.js | Spring Boot 3.1.5 |
| **Security** | bcryptjs + JWT | Spring Security + BCrypt + JWT |
| **Runtime** | Node.js | JVM |
| **Package Manager** | npm | Maven |
| **Port** | 3000 | 8080 |
| **Configuration** | .env file | application.properties |

## 🚦 Quick Start

### Node.js Version

```bash
cd nodejs-auth
npm install
npm start
# Visit: http://localhost:3000
```

### Java Version

```bash
cd java-auth
mvn spring-boot:run
# Visit: http://localhost:8080
```

## 📋 API Endpoints

Both implementations provide the same REST API:

| Method | Endpoint | Description | Authentication Required |
|--------|----------|-------------|----------------------|
| POST | `/api/signup` | Register new user | No |
| POST | `/api/signin` | Authenticate user | No |
| GET | `/api/profile` | Get user profile | Yes (Bearer token) |

### Request/Response Examples

#### Sign Up Request
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

#### Sign Up/Sign In Response
```json
{
  "message": "User created successfully",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com"
  }
}
```

#### Profile Response
```json
{
  "user": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "createdAt": "2025-01-15T10:30:00"
  }
}
```

## 🔐 Security Features

### Common Security Measures
- **Password Hashing**: Secure storage using bcrypt/BCrypt
- **JWT Tokens**: Stateless authentication with 24-hour expiration
- **Input Validation**: Server-side validation for all inputs
- **CORS Support**: Cross-origin resource sharing configuration

### Node.js Specific
- **bcryptjs** with 10 salt rounds
- **jsonwebtoken** library for JWT handling
- **Express middleware** for authentication

### Java Specific
- **Spring Security** integration
- **Bean Validation** with annotations
- **BCryptPasswordEncoder** from Spring Security
- **Stateless session management**

## 🎨 Frontend Features

Both implementations include the same responsive web interface:

- **Modern Design**: Clean, professional appearance
- **Responsive Layout**: Works on desktop and mobile devices
- **Tab Navigation**: Switch between Sign In and Sign Up forms
- **Real-time Validation**: Client-side form validation
- **Error Handling**: User-friendly error messages
- **JWT Token Management**: Automatic token storage and usage
- **Dashboard**: Protected user profile view

## 🧪 Testing

### Manual Testing
1. Visit the application URL
2. Try signing up with a new account
3. Sign in with the created account
4. View the dashboard with user information
5. Test logout functionality

### API Testing with curl

#### Node.js (Port 3000)
```bash
# Sign Up
curl -X POST http://localhost:3000/api/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"password123"}'

# Sign In
curl -X POST http://localhost:3000/api/signin \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}'
```

#### Java (Port 8080)
```bash
# Sign Up
curl -X POST http://localhost:8080/api/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"password123"}'

# Sign In
curl -X POST http://localhost:8080/api/signin \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}'
```

## 📈 Production Considerations

### For Both Implementations
- **Database Integration**: Replace in-memory storage with a proper database
- **Environment Variables**: Use secure configuration management
- **HTTPS**: Enable SSL/TLS encryption
- **Rate Limiting**: Prevent brute force attacks
- **Logging**: Implement comprehensive logging
- **Monitoring**: Add health checks and metrics

### Node.js Specific
- **Process Management**: Use PM2 or similar for production
- **Database**: Consider MongoDB with Mongoose or PostgreSQL with Sequelize
- **Validation**: Add express-validator for robust input validation

### Java Specific
- **Database**: Integrate Spring Data JPA with PostgreSQL or MySQL
- **Profiles**: Use Spring profiles for different environments
- **Actuator**: Enable Spring Boot Actuator for monitoring
- **Containerization**: Consider Docker deployment

## 🤝 Contributing

Feel free to submit issues, create pull requests, or suggest improvements for either implementation.

## 📄 License

MIT License - feel free to use these implementations as a starting point for your own projects.

## 🎯 Next Steps

Consider adding these features:
- Email verification during signup
- Password reset functionality
- Role-based authorization (admin, user, etc.)
- OAuth integration (Google, GitHub, etc.)
- Two-factor authentication (2FA)
- Account lockout after failed attempts
- Password strength requirements
- Session management improvements
