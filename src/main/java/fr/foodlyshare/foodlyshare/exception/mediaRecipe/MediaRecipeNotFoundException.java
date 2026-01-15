package fr.foodlyshare.foodlyshare.exception.mediaRecipe;

import org.springframework.http.HttpStatus;

public class MediaRecipeNotFoundException extends MediaRecipeException {
    public MediaRecipeNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "MEDIA_RECIPE_NOT_FOUND_RECIPE");
    }
}
