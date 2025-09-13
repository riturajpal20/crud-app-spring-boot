package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.Student.Entity.AuthenticationEntity;
import com.example.Student.Repository.AuthenticationRepo;
import com.example.Student.util.JwtUtil;
import java.util.List;

@Service
public class AuthenticationService {

    @Autowired
    private AuthenticationRepo authenticationRepo;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // ✅ Register a new user (with password hashing)
    public AuthenticationEntity registerUser(AuthenticationEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return authenticationRepo.save(user);
    }

    // ✅ Login logic: returns JWT token if successful
    public String loginUser(String username, String password) {
       List<AuthenticationEntity> users = authenticationRepo.findByUsername(username);

    if (users.isEmpty()) {
        throw new RuntimeException("User not found");
    }

    // 👇 always take the first user
    AuthenticationEntity user = users.get(0);

    // ✅ Only check with BCrypt
    if (passwordEncoder.matches(password, user.getPassword())) {
        return jwtUtil.generateToken(username);
    } else {
        throw new RuntimeException("Invalid credentials");
    }

        if (passwordEncoder.matches(password, user.getPassword())) {
            return jwtUtil.generateToken(username);
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}
