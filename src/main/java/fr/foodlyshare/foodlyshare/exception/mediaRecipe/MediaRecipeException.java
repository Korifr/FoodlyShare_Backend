package fr.foodlyshare.foodlyshare.exception.mediaRecipe;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux media de recettes
public class MediaRecipeException extends BaseException {
    public MediaRecipeException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
