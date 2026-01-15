package fr.foodlyshare.foodlyshare.exception.country;

import org.springframework.http.HttpStatus;

public class CountryValidationException extends CountryException {
  public CountryValidationException(String message) {
    super(message, HttpStatus.BAD_REQUEST, "COUNTRY_VALIDATION");
  }
}
