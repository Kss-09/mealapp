package com.mealapp.backend.entity;

import com.mealapp.backend.enums.Role;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "users")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder

    public class User {
        @Id
        private String id;

        private String fullName;

        private String email;

        private String password;

        private String phone;

        private Role role;

        private LocalDateTime createdAt;
    }
