package fr.foodlyshare.foodlyshare.exception.step;

import org.springframework.http.HttpStatus;

public class StepNotFoundException extends StepException {
    public StepNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "STEP_NOT_FOUND");
    }
}
