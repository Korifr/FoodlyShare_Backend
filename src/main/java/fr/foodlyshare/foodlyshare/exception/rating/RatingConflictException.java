package fr.foodlyshare.foodlyshare.exception.rating;

import org.springframework.http.HttpStatus;


// 409 - Conflit de données (L'utilisateur tente de noter deux fois la recette)
public class RatingConflictException extends RatingException {
    public RatingConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "RATING_CONFLICT");
    }
}
