package fr.foodlyshare.foodlyshare.exception.tag;

import org.springframework.http.HttpStatus;

public class TagConflictException extends TagException {
  public TagConflictException(String message) {
    super(message, HttpStatus.CONFLICT, "TAG_CONFLICT");
  }
}
