package com.mealapp.backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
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

    @Indexed
    private String restaurantId;

    @Indexed
    private String name;

    private String description;

    @Builder.Default
    private Double price = 0.0;

    private String category;

    // BREAKFAST / LUNCH / DINNER
    private String mealType;

    @Builder.Default
    private Boolean veg = true;

    @Builder.Default
    private Boolean available = true;

    private Integer preparationTime;

    @Builder.Default
    private Double rating = 0.0;

    @Builder.Default
    private Integer totalReviews = 0;

    @Builder.Default
    private Double discount = 0.0;

    private Integer calories;

    private Double protein;

    private Double carbs;

    private Double fat;

    private String imageUrl;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;
}