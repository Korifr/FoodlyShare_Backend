package fr.foodlyshare.foodlyshare.exception.ingredient;

import org.springframework.http.HttpStatus;

public class IngredientNotFoundException extends IngredientException{
    public IngredientNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "INGREDIENT_NOT_FOUND");
    }
}
