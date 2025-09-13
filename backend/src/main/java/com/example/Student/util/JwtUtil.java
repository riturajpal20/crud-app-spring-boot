package com.example.Student.util;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {

    // Secret key for signing JWT (keep it safe!)
    private final String SECRET_KEY = "mysecretkey12345";

    // Token validity: e.g., 1 hour
    private final long EXPIRATION_TIME = 1000 * 60 * 60;

    // Generate JWT token for a given username
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)                 // Subject is the username
                .setIssuedAt(new Date())              // Issue time
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Expiration
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)  // Sign with secret key
                .compact();
    }

    // Validate token and get username
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // Check if token is expired
    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // Extract claims from token
    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}
