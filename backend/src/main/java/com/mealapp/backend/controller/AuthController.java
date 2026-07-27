package com.mealapp.backend.controller;

import com.mealapp.backend.dto.*;
import com.mealapp.backend.service.impl.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse registerUser(
            @Valid
            @RequestBody RegisterRequest request
    ) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        String token = userService.login(request);
        return new AuthResponse(token);
    }
}
