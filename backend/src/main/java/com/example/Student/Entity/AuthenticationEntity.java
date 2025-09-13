// Author: Rituraj Pal

package com.example.Student.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")   // MongoDB collection name
public class AuthenticationEntity {

    @Id
    private String id;  // MongoDB usually uses String for ObjectId

    private String username;
    private String email;
    private String password;  // NOTE: Always store password encrypted (e.g., BCrypt)

    // Default constructor (needed by Spring Data)
    public AuthenticationEntity() {}

    // Constructor
    public AuthenticationEntity(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "AuthenticationEntity{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
