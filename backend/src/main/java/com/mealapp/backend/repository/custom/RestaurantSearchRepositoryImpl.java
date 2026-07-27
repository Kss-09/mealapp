package com.mealapp.backend.repository.custom;

import com.mealapp.backend.dto.RestaurantSearchRequest;
import com.mealapp.backend.entity.Restaurant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RestaurantSearchRepositoryImpl
        implements RestaurantSearchRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<Restaurant> searchRestaurants(
            RestaurantSearchRequest request
    ) {

        Query query = new Query();

        query.addCriteria(
                Criteria.where("approved").is(true)
        );

        if (request.getKeyword() != null &&
                !request.getKeyword().isBlank()) {

            query.addCriteria(
                    new Criteria().orOperator(

                            Criteria.where("restaurantName")
                                    .regex(request.getKeyword(), "i"),

                            Criteria.where("description")
                                    .regex(request.getKeyword(), "i")
                    )
            );
        }

        if (request.getCuisine() != null &&
                !request.getCuisine().isBlank()) {

            query.addCriteria(
                    Criteria.where("cuisineType")
                            .is(request.getCuisine())
            );
        }

        if (request.getMinRating() != null) {

            query.addCriteria(
                    Criteria.where("rating")
                            .gte(request.getMinRating())
            );
        }

        if (request.getPriceCategory() != null) {

            query.addCriteria(
                    Criteria.where("priceCategory")
                            .is(request.getPriceCategory().name())
            );
        }

        if (Boolean.TRUE.equals(request.getOpenNow())) {

            query.addCriteria(
                    Criteria.where("isOpen")
                            .is(true)
            );
        }

        switch (request.getSortBy()) {

            case "deliveryTime" ->

                    query.with(
                            Sort.by(
                                    Sort.Direction.ASC,
                                    "deliveryTime"
                            )
                    );

            case "name" ->

                    query.with(
                            Sort.by(
                                    Sort.Direction.ASC,
                                    "restaurantName"
                            )
                    );

            default ->

                    query.with(
                            Sort.by(
                                    Sort.Direction.DESC,
                                    "rating"
                            )
                    );
        }

        query.skip(
                (long) request.getPage()
                        * request.getSize()
        );

        query.limit(request.getSize());

        return mongoTemplate.find(
                query,
                Restaurant.class
        );
    }

}