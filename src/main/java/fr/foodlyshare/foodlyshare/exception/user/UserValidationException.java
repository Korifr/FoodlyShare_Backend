package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;


// 400 - Bad Request (la requête est incorrecte)
public class UserValidationException extends UserException {
  public UserValidationException(String message) {
    super(message, HttpStatus.BAD_REQUEST, "USER_VALIDATION_ERROR");
  }
}
