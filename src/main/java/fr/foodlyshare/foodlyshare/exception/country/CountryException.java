package fr.foodlyshare.foodlyshare.exception.country;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions des pays
public class CountryException extends BaseException {
    public CountryException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
