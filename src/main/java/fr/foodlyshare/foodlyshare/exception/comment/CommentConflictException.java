package fr.foodlyshare.foodlyshare.exception.comment;


import org.springframework.http.HttpStatus;


// 409 - Conflit de données (L'utilisateur tente de commenter deux fois une recette)
public class CommentConflictException extends CommentException {
  public CommentConflictException(String message) {
    super(message, HttpStatus.CONFLICT, "COMMENT_CONFLICT");
  }
}
