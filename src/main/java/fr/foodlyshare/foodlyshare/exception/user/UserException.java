package fr.foodlyshare.foodlyshare.exception.user;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;

// Englobe toutes les exceptions liées aux utilisateurs
public class UserException extends BaseException {
  public UserException(String message, HttpStatus status, String code) {
    super(message, status, code);
  }
}
