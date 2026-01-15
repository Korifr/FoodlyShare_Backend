package fr.foodlyshare.foodlyshare.exception.rating;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux notes
public class RatingException extends BaseException {
    public RatingException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
