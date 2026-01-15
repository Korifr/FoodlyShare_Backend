package fr.foodlyshare.foodlyshare.exception.ingredient;

import org.springframework.http.HttpStatus;

public class IngredientConflictException extends IngredientException {
    public IngredientConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "INGREDIENT_CONFLICT");
    }
}
