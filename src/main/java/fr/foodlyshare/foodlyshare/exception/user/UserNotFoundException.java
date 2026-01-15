package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;


// 404 - Not Found (Ressource non trouvée)
public class UserNotFoundException extends UserException {
    public UserNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "USER_NOT_FOUND");
    }
}
