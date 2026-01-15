package fr.foodlyshare.foodlyshare.exception.category;

import org.springframework.http.HttpStatus;

public class CategoryNotFoundException extends CategoryException {
    public CategoryNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "CATEGORY_NOT_FOUND");
    }
}
