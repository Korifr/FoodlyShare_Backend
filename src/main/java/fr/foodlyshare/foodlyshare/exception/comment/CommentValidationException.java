package fr.foodlyshare.foodlyshare.exception.comment;

import org.springframework.http.HttpStatus;

public class CommentValidationException extends CommentException {
    public CommentValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "COMMENT_VALIDATION_ERROR");
    }
}
