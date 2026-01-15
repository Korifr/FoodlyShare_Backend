package fr.foodlyshare.foodlyshare.exception.user;

import org.springframework.http.HttpStatus;

public class UserAvatarNotFound extends UserException {
    public UserAvatarNotFound(String message) {
        super(message, HttpStatus.NOT_FOUND, "USER_AVATAR_NOT_FOUND");
    }
}
