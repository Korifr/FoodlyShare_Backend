package fr.foodlyshare.foodlyshare.exception.rating;

import org.springframework.http.HttpStatus;

public class RatingValidationException extends RatingException {
    public RatingValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "RATING_VALIDATION_ERROR");
    }
}
