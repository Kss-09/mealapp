package com.mealapp.backend.dto;

import com.mealapp.backend.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class UserResponse {
    private String id;

    private String fullName;

    private String email;

    private String phone;

    private Role role;
}
