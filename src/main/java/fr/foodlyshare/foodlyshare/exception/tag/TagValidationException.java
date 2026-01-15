package fr.foodlyshare.foodlyshare.exception.tag;

import org.springframework.http.HttpStatus;

public class TagValidationException extends TagException {
    public TagValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "TAG_VALIDATION");
    }
}
