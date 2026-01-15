package fr.foodlyshare.foodlyshare.exception.recipe;

import org.springframework.http.HttpStatus;

public class RecipeNotFoundException extends RecipeException {
    public RecipeNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "RECIPE_NOT_FOUND");
    }
}
