package fr.foodlyshare.foodlyshare.exception.mediaRecipe;

import org.springframework.http.HttpStatus;

public class MediaRecipeConflictException extends MediaRecipeException {
    public MediaRecipeConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "MEDIA_RECIPE_CONFLICT");
    }
}
