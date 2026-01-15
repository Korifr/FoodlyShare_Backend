package fr.foodlyshare.foodlyshare.exception.tag;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux tags
public class TagException extends BaseException {
    public TagException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
