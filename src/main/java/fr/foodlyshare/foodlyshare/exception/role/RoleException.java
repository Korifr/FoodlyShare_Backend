package fr.foodlyshare.foodlyshare.exception.role;

import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;

public class RoleException extends BaseException {
    public RoleException(String message, HttpStatus status, String code) {super(message, status, code);}
}
