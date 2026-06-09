package com.mealapp.backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "restaurants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {
    @Id
    private String id;

    private String ownerId;

    private String restaurantName;

    private String description;

    private String address;

    private String cuisineType;

    private Double ranting;

    private Boolean approved;

    private LocalDateTime createdAt;
}
