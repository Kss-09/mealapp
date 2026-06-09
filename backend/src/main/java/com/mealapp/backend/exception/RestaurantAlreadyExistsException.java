package com.mealapp.backend.exception;

public class RestaurantAlreadyExistsException extends RuntimeException{

    public RestaurantAlreadyExistsException(String message) {
        super(message);
    }
}
