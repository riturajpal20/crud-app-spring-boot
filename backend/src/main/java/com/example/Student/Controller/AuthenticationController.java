

package com.example.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Student.Service.AuthenticationService;
import com.example.Student.Entity.AuthenticationEntity;
import com.example.Student.DTO.AuthResponse;
import com.example.Student.DTO.AuthRequest;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/register")
    public AuthenticationEntity registerStudent(@RequestBody AuthenticationEntity student) {
        return authenticationService.registerUser(student);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        String token = authenticationService.loginUser(request.getUsername(), request.getPassword());
        return new AuthResponse(token);
    }
}
