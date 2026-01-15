package fr.foodlyshare.foodlyshare.exception.measuringUnit;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;


// Englobe toutes les exceptions de l'ingredient
public class MeasuringUnitException extends BaseException {
    public MeasuringUnitException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
