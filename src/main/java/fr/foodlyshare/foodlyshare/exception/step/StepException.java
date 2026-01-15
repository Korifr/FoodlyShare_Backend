package fr.foodlyshare.foodlyshare.exception.step;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions liées aux steps
public class StepException extends BaseException {
  public StepException(String message, HttpStatus status, String code) {
    super(message, status, code);
  }
}
