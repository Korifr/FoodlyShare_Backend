package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;


// 403 - Accès Refusé (l'utilisateur n'a pas les permissions requises)
public class UserForbiddenException extends UserException {
    public UserForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN, "USER_FORBIDDEN");
    }
}
