package com.example.auth.service;

import com.example.auth.model.User;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final Map<String, User> usersByEmail = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public User createUser(String name, String email, String hashedPassword) {
        if (usersByEmail.containsKey(email)) {
            throw new RuntimeException("User already exists with this email");
        }

        User user = new User(name, email, hashedPassword);
        user.setId(idGenerator.getAndIncrement());
        
        users.put(user.getId(), user);
        usersByEmail.put(email, user);
        
        return user;
    }

    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(usersByEmail.get(email));
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean existsByEmail(String email) {
        return usersByEmail.containsKey(email);
    }
}
