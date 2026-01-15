package fr.foodlyshare.foodlyshare.exception;

import org.springframework.http.HttpStatus;

public class ErrorGlobal extends BaseException {
    public ErrorGlobal(String message) {
        super(message, HttpStatus.NOT_FOUND, "ALL_ELEMENT_NOT_FOUND");
    }
}
