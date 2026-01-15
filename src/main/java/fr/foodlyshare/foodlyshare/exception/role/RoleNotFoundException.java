package fr.foodlyshare.foodlyshare.exception.role;

import org.springframework.http.HttpStatus;

public class RoleNotFoundException extends RoleException {
    public RoleNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "ROLE_NOT_FOUND");
    }
}
