package fr.foodlyshare.foodlyshare.exception.comment;


import fr.foodlyshare.foodlyshare.exception.BaseException;
import org.springframework.http.HttpStatus;

// Englobe toutes les exceptions liées aux commentaires
public class CommentException extends BaseException {
    public CommentException(String message, HttpStatus status, String code) {
        super(message, status, code);
    }
}
