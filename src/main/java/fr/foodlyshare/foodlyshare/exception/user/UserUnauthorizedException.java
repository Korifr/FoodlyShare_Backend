package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;


// 401 - Utilisateur non authentifié (L'utilisateur n'est pas connecté et tente d'accéder à une ressource protégée)
public class UserUnauthorizedException extends UserException {
    public UserUnauthorizedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED, "USER_UNAUTHORIZED");
    }
}
