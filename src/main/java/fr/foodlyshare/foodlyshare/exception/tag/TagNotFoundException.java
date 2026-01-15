package fr.foodlyshare.foodlyshare.exception.tag;

import org.springframework.http.HttpStatus;

public class TagNotFoundException extends TagException {
    public TagNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "TAG_NOT_FOUND");
    }
}
