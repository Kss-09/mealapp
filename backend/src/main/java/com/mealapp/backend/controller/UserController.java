package com.mealapp.backend.controller;

import com.mealapp.backend.dto.UpdateProfileRequest;
import com.mealapp.backend.dto.UserResponse;
import com.mealapp.backend.service.impl.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public UserResponse getCurrentUser(){
        return userService.getCurrentUser();
    }

    @PutMapping("/update-profile")
    public UserResponse updateProfile(
            @Valid
            @RequestBody
            UpdateProfileRequest request)
    {
        return userService.updateProfile(request);
    }
}

