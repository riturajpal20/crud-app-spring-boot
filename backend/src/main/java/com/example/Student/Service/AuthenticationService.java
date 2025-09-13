package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Student.Entity.AuthenticationEntity;
import com.example.Student.Repository.AuthenticationRepo;
import com.example.Student.util.JwtUtil;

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
    AuthenticationEntity user = authenticationRepo.findByUsername(username);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    if (passwordEncoder.matches(password, user.getPassword())) {
        return jwtUtil.generateToken(username);
    } else {
        throw new RuntimeException("Invalid credentials");
    }
}

}
