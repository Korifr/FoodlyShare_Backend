package fr.foodlyshare.foodlyshare.exception.measuringUnit;

import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientException;
import org.springframework.http.HttpStatus;

public class MeasuringUnitConflictException extends MeasuringUnitException {
    public MeasuringUnitConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "MEASURING_UNIT_CONFLICT");
    }
}
