package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;


// 409 - Conflit de données (L'utilisateur tente d'ajouter une ressource qui existe deja)
public class UserConflictException extends UserException {
    public UserConflictException(String message) {
        super(message, HttpStatus.CONFLICT, "USER_CONFLICT");
    }
}
