package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.*;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.exception.UserAlreadyExistsException;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.UserService;
import com.mealapp.backend.util.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.mealapp.backend.dto.UpdateProfileRequest;
import com.mealapp.backend.dto.UserResponse;
import com.mealapp.backend.util.AuthUtil;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final AuthUtil authUtil;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public UserResponse updateProfile( UpdateProfileRequest request) {
        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        if(request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }

        if(request.getPhone() != null){
            user.setPhone(request.getPhone());
        }

        User updateUser = userRepository.save(user);

        return UserResponse.builder()
                .id(updateUser.getId())
                .fullName(updateUser.getFullName())
                .email(updateUser.getEmail())
                .phone(updateUser.getPhone())
                .role(updateUser.getRole())
                .build();
    }

    public UserResponse getCurrentUser() {
        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

    public UserResponse registerUser(
            RegisterRequest request
    ) {

        boolean userExists = userRepository
                .findByEmail(request.getEmail())
                .isPresent();

        if (userExists) {

            throw new UserAlreadyExistsException(
                    "Email already registered"
            );
        }

        User user = User.builder()

                .fullName(request.getFullName())

                .email(request.getEmail())

                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )

                .phone(request.getPhone())

                .role(request.getRole())

                .createdAt(LocalDateTime.now())

                .build();

        User savedUser = userRepository.save(user);

        return UserResponse.builder()

                .id(savedUser.getId())

                .fullName(savedUser.getFullName())

                .email(savedUser.getEmail())

                .phone(savedUser.getPhone())

                .role(savedUser.getRole())

                .build();
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(
                        request.getEmail()
                )

                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        boolean passwordMatches =
                passwordEncoder.matches(

                        request.getPassword(),

                        user.getPassword()
                );

        if (!passwordMatches) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }

        return jwtService.generateToken(
                user.getEmail()
        );
    }
}