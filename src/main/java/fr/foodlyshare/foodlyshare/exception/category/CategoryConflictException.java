package fr.foodlyshare.foodlyshare.exception.category;

import org.springframework.http.HttpStatus;

public class CategoryConflictException extends CategoryException {
  public CategoryConflictException(String message) {
    super(message, HttpStatus.CONFLICT, "CATEGORY_CONFLICT");
  }
}
