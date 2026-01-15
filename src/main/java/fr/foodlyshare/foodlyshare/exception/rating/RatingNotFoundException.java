package fr.foodlyshare.foodlyshare.exception.rating;

import org.springframework.http.HttpStatus;

public class RatingNotFoundException extends RatingException {
    public RatingNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "RATING_NOT_FOUND");
    }
}
