package fr.foodlyshare.foodlyshare.exception.country;

import org.springframework.http.HttpStatus;

public class CountryNotFoundException extends CountryException {
    public CountryNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "COUNTRY_NOT_FOUND");
    }
}
