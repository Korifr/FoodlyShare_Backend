package fr.foodlyshare.foodlyshare.exception.measuringUnit;

import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientException;
import org.springframework.http.HttpStatus;

public class MeasuringUnitValidationException extends MeasuringUnitException {
    public MeasuringUnitValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "MEASURING_UNIT_VALIDATION");
    }
}
