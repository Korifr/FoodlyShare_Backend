package fr.foodlyshare.foodlyshare.exception.comment;

import org.springframework.http.HttpStatus;

public class CommentNotFoundException extends CommentException {
    public CommentNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "COMMENT_NOT_FOUND");
    }
}
