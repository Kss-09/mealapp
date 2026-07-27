package com.mealapp.backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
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

    @Indexed
    private String ownerId;

    @Indexed
    private String restaurantName;

    private String description;

    private String address;

    @Indexed
    private String cuisineType;

    @Builder.Default
    private Double rating = 0.0;

    @Builder.Default
    private Integer totalReviews = 0;

    @Builder.Default
    private Boolean approved = false;

    @Builder.Default
    private Boolean isOpen = true;

    private Double latitude;

    private Double longitude;

    private Integer deliveryTime;

    private Double deliveryFee;

    private String priceCategory;

    private String phone;

    private String logoUrl;

    private String bannerUrl;

    private String openingTime;

    private String closingTime;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;
}