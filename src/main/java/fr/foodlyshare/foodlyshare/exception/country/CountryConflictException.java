package fr.foodlyshare.foodlyshare.exception.country;

import org.springframework.http.HttpStatus;

public class CountryConflictException extends CountryException {
    public CountryConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "COUNTRY_CONFLICT");
    }
}
