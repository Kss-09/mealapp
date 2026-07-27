package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.auth.LoginRequest;
import com.mealapp.backend.dto.auth.RegisterRequest;
import com.mealapp.backend.dto.auth.AuthResponse;
import com.mealapp.backend.dto.user.UpdateProfileRequest;
import com.mealapp.backend.dto.user.UserResponse;

public interface UserService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserResponse getCurrentUser();

    UserResponse updateProfile(UpdateProfileRequest request);
}