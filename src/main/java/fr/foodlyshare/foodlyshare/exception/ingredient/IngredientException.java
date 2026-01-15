package fr.foodlyshare.foodlyshare.exception.ingredient;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions de l'ingredient
public class IngredientException extends BaseException {
    public IngredientException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
