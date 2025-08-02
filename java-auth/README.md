# Java Spring Boot Authentication Application

A simple signin and signup application built with Java, Spring Boot, Spring Security, and JWT authentication.

## Features

- User registration (sign up)
- User authentication (sign in)
- JWT token-based authentication
- Password hashing with BCrypt
- Protected routes with Spring Security
- Responsive web interface
- In-memory user storage (for demonstration)
- RESTful API design

## Technologies Used

- **Java 17** - Programming language
- **Spring Boot 3.1.5** - Application framework
- **Spring Security** - Security framework
- **Spring Web** - Web framework
- **JWT (io.jsonwebtoken)** - Token-based authentication
- **BCrypt** - Password hashing
- **Maven** - Dependency management and build tool

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. Navigate to the project directory:
   ```bash
   cd java-auth
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

   Or build and run the JAR:
   ```bash
   mvn clean package
   java -jar target/java-auth-app-0.0.1-SNAPSHOT.jar
   ```

4. Open your browser and navigate to:
   ```
   http://localhost:8080
   ```

## API Endpoints

### Authentication Endpoints

- **POST /api/signup** - Register a new user
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123"
  }
  ```

- **POST /api/signin** - Sign in a user
  ```json
  {
    "email": "john@example.com",
    "password": "password123"
  }
  ```

- **GET /api/profile** - Get user profile (requires Authorization header)
  ```
  Authorization: Bearer <jwt_token>
  ```

### Web Interface

- **GET /** - Main application interface

## Project Structure

```
java-auth/
├── pom.xml                                    # Maven configuration
├── src/
│   └── main/
│       ├── java/com/example/auth/
│       │   ├── JavaAuthApplication.java      # Main application class
│       │   ├── config/
│       │   │   └── SecurityConfig.java       # Security configuration
│       │   ├── controller/
│       │   │   ├── AuthController.java       # Authentication endpoints
│       │   │   └── HomeController.java       # Web interface controller
│       │   ├── dto/
│       │   │   ├── AuthResponse.java         # Authentication response DTO
│       │   │   ├── ErrorResponse.java        # Error response DTO
│       │   │   ├── SignInRequest.java        # Sign in request DTO
│       │   │   └── SignUpRequest.java        # Sign up request DTO
│       │   ├── model/
│       │   │   └── User.java                 # User entity
│       │   └── service/
│       │       ├── JwtService.java           # JWT token service
│       │       └── UserService.java          # User management service
│       └── resources/
│           ├── application.properties         # Application configuration
│           └── static/
│               └── index.html                # Frontend interface
└── README.md                                 # This file
```

## Features Explained

### Authentication Flow

1. **Sign Up**: User provides name, email, and password
   - Input validation with Bean Validation
   - Password is hashed using BCrypt
   - User is stored in memory
   - JWT token is generated and returned

2. **Sign In**: User provides email and password
   - Input validation
   - Password is verified against stored hash
   - JWT token is generated and returned

3. **Protected Routes**: Require valid JWT token in Authorization header

### Security Features

- **Spring Security** integration
- **BCrypt** password hashing
- **JWT** tokens with configurable expiration (24 hours default)
- **CORS** configuration for cross-origin requests
- **Input validation** with Bean Validation annotations
- **Stateless** session management

### Key Components

#### SecurityConfig
- Configures Spring Security
- Disables CSRF for stateless API
- Sets up CORS configuration
- Defines public and protected endpoints

#### JwtService
- Generates JWT tokens
- Validates JWT tokens
- Extracts user information from tokens

#### UserService
- Manages user storage and retrieval
- Thread-safe in-memory storage
- User existence checking

#### DTOs (Data Transfer Objects)
- **SignUpRequest/SignInRequest**: Input validation
- **AuthResponse**: Standardized authentication response
- **ErrorResponse**: Consistent error formatting

## Configuration

### Application Properties

```properties
# Server Configuration
server.port=8080

# JWT Configuration
app.jwt.secret=myVerySecretJWTKeyForAuthenticationPurposes
app.jwt.expiration=86400000

# Logging Configuration
logging.level.com.example.auth=DEBUG
```

## Usage

1. **Sign Up**: Create a new account with name, email, and password (minimum 6 characters)
2. **Sign In**: Login with your email and password
3. **Dashboard**: View your profile information after successful authentication
4. **Logout**: Clear your session and return to login screen

## API Testing

You can test the API endpoints using tools like Postman or curl:

### Sign Up Example
```bash
curl -X POST http://localhost:8080/api/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","password":"password123"}'
```

### Sign In Example
```bash
curl -X POST http://localhost:8080/api/signin \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"password123"}'
```

### Get Profile Example
```bash
curl -X GET http://localhost:8080/api/profile \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

## Notes

- This application uses in-memory storage for demonstration purposes
- In production, integrate with a database (JPA with PostgreSQL, MySQL, etc.)
- Change the JWT secret in production to a strong, randomly generated key
- Consider adding features like:
  - Database integration (JPA/Hibernate)
  - Email verification
  - Password reset functionality
  - Rate limiting
  - Refresh tokens
  - Role-based authorization

## Development

### Adding Database Support

To add database support, include these dependencies in `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

Then annotate the User model with JPA annotations and create a UserRepository.

### Building for Production

```bash
mvn clean package -DskipTests
java -jar target/java-auth-app-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## License

MIT License
