package fr.foodlyshare.foodlyshare.exception.mediaRecipe;

import org.springframework.http.HttpStatus;

public class MediaRecipeValidationException extends MediaRecipeException {
    public MediaRecipeValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "MEDIA_RECIPE_VALIDATION_ERROR");
    }
}
