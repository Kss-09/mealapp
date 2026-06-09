package com.mealapp.backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "meals")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Meal {

    @Id
    private String id;

    private String restaurantId;

    private String name;

    private String description;

    private Double price;

    private Integer calories;

    private String category;

    private String imageUrl;

    private Boolean available;

    private LocalDateTime createdAt;
}