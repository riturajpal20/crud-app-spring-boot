package com.example.Student.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.Student.Entity.AuthenticationEntity;

public interface AuthenticationRepo extends MongoRepository<AuthenticationEntity, String> {

    // Custom query method: find by username
    AuthenticationEntity findByUsername(String username);

    // Optional: find by email
    AuthenticationEntity findByEmail(String email);
}
