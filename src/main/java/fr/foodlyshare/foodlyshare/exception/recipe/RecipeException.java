package fr.foodlyshare.foodlyshare.exception.recipe;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux categories
public class RecipeException extends BaseException {
    public RecipeException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
