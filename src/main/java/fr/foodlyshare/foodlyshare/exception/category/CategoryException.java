package fr.foodlyshare.foodlyshare.exception.category;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux categories
public class CategoryException extends BaseException {
    public CategoryException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
