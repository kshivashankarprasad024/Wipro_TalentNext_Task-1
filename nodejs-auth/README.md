# Node.js Authentication Application

A simple signin and signup application built with Node.js, Express.js, and JWT authentication.

## Features

- User registration (sign up)
- User authentication (sign in)
- JWT token-based authentication
- Password hashing with bcrypt
- Protected routes
- Responsive web interface
- In-memory user storage (for demonstration)

## Technologies Used

- **Node.js** - JavaScript runtime
- **Express.js** - Web framework
- **JWT (jsonwebtoken)** - Token-based authentication
- **bcryptjs** - Password hashing
- **CORS** - Cross-origin resource sharing
- **dotenv** - Environment variable management

## Getting Started

### Prerequisites

- Node.js (version 14 or higher)
- npm (Node Package Manager)

### Installation

1. Navigate to the project directory:
   ```bash
   cd nodejs-auth
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Create a `.env` file (already provided) and customize if needed:
   ```
   PORT=3000
   JWT_SECRET=your-super-secret-jwt-key-change-this-in-production
   ```

### Running the Application

1. Start the server:
   ```bash
   npm start
   ```

   Or for development with auto-restart:
   ```bash
   npm run dev
   ```

2. Open your browser and navigate to:
   ```
   http://localhost:3000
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

### Utility Endpoints

- **GET /api/users** - Get all users (for testing)

## Project Structure

```
nodejs-auth/
├── server.js              # Main server file
├── package.json           # Dependencies and scripts
├── .env                   # Environment variables
├── public/
│   └── index.html         # Frontend interface
└── README.md             # This file
```

## Features Explained

### Authentication Flow

1. **Sign Up**: User provides name, email, and password
   - Password is hashed using bcrypt
   - User is stored in memory
   - JWT token is generated and returned

2. **Sign In**: User provides email and password
   - Password is verified against stored hash
   - JWT token is generated and returned

3. **Protected Routes**: Require valid JWT token in Authorization header

### Security Features

- Password hashing with bcrypt (10 salt rounds)
- JWT tokens with 24-hour expiration
- Input validation
- CORS enabled for cross-origin requests

## Usage

1. **Sign Up**: Create a new account with name, email, and password
2. **Sign In**: Login with your email and password
3. **Dashboard**: View your profile information after successful authentication
4. **Logout**: Clear your session and return to login screen

## Notes

- This application uses in-memory storage for demonstration purposes
- In production, use a proper database (MongoDB, PostgreSQL, etc.)
- Change the JWT secret in production to a strong, randomly generated key
- Consider adding rate limiting, email verification, and other security measures for production use

## Development

To modify the application:

1. **Backend Logic**: Edit `server.js`
2. **Frontend Interface**: Edit `public/index.html`
3. **Configuration**: Edit `.env` file
4. **Dependencies**: Modify `package.json`

## License

MIT License
