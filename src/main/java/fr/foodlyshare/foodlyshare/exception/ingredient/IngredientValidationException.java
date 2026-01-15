package fr.foodlyshare.foodlyshare.exception.ingredient;

import org.springframework.http.HttpStatus;

public class IngredientValidationException extends IngredientException {
    public IngredientValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "INGREDIENT_VALIDATION");
    }
}
