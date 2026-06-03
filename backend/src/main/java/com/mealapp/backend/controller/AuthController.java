package com.mealapp.backend.controller;

import com.mealapp.backend.dto.AuthResponse;
import com.mealapp.backend.dto.LoginRequest;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.security.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user){

        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        String token = userService.login(request);
        return new AuthResponse(token);
    }
}
