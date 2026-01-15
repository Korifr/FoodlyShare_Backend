package fr.foodlyshare.foodlyshare.exception.recipe;

import org.springframework.http.HttpStatus;

public class RecipeValidationException extends RecipeException {
    public RecipeValidationException(String message, HttpStatus status, String code) {
        super(message, HttpStatus.BAD_REQUEST, "RECIPE_VALIDATION_ERROR");
    }
}
