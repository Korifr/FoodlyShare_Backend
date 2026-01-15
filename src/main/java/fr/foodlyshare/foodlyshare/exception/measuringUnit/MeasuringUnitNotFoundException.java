package fr.foodlyshare.foodlyshare.exception.measuringUnit;

import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientException;
import org.springframework.http.HttpStatus;

public class MeasuringUnitNotFoundException extends MeasuringUnitException {
    public MeasuringUnitNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "MEASURING_UNIT_NOT_FOUND");
    }
}
