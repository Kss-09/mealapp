package com.mealapp.backend.entity;

import com.mealapp.backend.enums.TrackingStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "tracking_locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingLocation {

    @Id
    private String id;

    @Indexed
    private String orderId;

    @Indexed
    private String driverId;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double heading;

    private TrackingStatus status;

    @Builder.Default
    private LocalDateTime updatedAt = LocalDateTime.now();
}