package fr.foodlyshare.foodlyshare.exception.step;

import org.springframework.http.HttpStatus;

public class StepValidationException extends StepException {
    public StepValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "STEP_VALIDATION_ERROR");
    }
}
