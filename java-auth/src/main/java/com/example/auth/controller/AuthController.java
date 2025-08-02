package com.example.auth.controller;

import com.example.auth.dto.*;
import com.example.auth.model.User;
import com.example.auth.service.JwtService;
import com.example.auth.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
        try {
            // Check if user already exists
            if (userService.existsByEmail(signUpRequest.getEmail())) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("User already exists with this email", 400));
            }

            // Hash password
            String hashedPassword = passwordEncoder.encode(signUpRequest.getPassword());

            // Create user
            User user = userService.createUser(
                    signUpRequest.getName(),
                    signUpRequest.getEmail(),
                    hashedPassword
            );

            // Generate JWT token
            String token = jwtService.generateToken(user.getId());

            // Return response
            AuthResponse response = new AuthResponse("User created successfully", token, user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Internal server error", 500));
        }
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@Valid @RequestBody SignInRequest signInRequest) {
        try {
            // Find user by email
            Optional<User> userOptional = userService.findByEmail(signInRequest.getEmail());
            if (userOptional.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid email or password", 400));
            }

            User user = userOptional.get();

            // Check password
            if (!passwordEncoder.matches(signInRequest.getPassword(), user.getPassword())) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid email or password", 400));
            }

            // Generate JWT token
            String token = jwtService.generateToken(user.getId());

            // Return response
            AuthResponse response = new AuthResponse("Sign in successful", token, user);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Internal server error", 500));
        }
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@RequestHeader("Authorization") String authHeader) {
        try {
            // Extract token from Authorization header
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new ErrorResponse("Access token required", 401));
            }

            String token = authHeader.substring(7); // Remove "Bearer " prefix

            // Validate token
            if (!jwtService.validateToken(token)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(new ErrorResponse("Invalid or expired token", 403));
            }

            // Get user ID from token
            Long userId = jwtService.getUserIdFromToken(token);

            // Find user
            Optional<User> userOptional = userService.findById(userId);
            if (userOptional.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("User not found", 404));
            }

            User user = userOptional.get();
            AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(user);

            return ResponseEntity.ok(new UserProfileResponse(userInfo));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Internal server error", 500));
        }
    }

    // Helper class for profile response
    public static class UserProfileResponse {
        private AuthResponse.UserInfo user;

        public UserProfileResponse(AuthResponse.UserInfo user) {
            this.user = user;
        }

        public AuthResponse.UserInfo getUser() {
            return user;
        }

        public void setUser(AuthResponse.UserInfo user) {
            this.user = user;
        }
    }
}
