package fr.foodlyshare.foodlyshare.exception.category;

import org.springframework.http.HttpStatus;

public class CategoryValidationException extends CategoryException {
    public CategoryValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "CATEGORY_VALIDATION_ERROR");
    }
}
