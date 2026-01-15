package fr.foodlyshare.foodlyshare.exception;


import fr.foodlyshare.foodlyshare.exception.category.CategoryException;
import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientException;
import fr.foodlyshare.foodlyshare.exception.mediaRecipe.MediaRecipeException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeException;
import fr.foodlyshare.foodlyshare.exception.tag.TagException;
import jdk.jshell.spi.ExecutionControl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Gestion de toutes les exceptions personnalisées
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(BaseException ex) {
        logger.error("Exception: {} - {}", ex.getCode(), ex.getMessage());

        ErrorResponse error = new ErrorResponse(
                ex.getStatus(),
                ex.getCode(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, ex.getStatus());
    }
//
//    // Gestion spécifique pour User
//    @ExceptionHandler(ExecutionControl.UserException.class)
//    public ResponseEntity<ErrorResponse> handleUserException(ExecutionControl.UserException ex) {
//        logger.error("User Exception: {} - {}", ex.getCode(), ex.getMessage());
//        return buildErrorResponse(ex);
//    }

    // Gestion spécifique pour Recipe
    @ExceptionHandler(RecipeException.class)
    public ResponseEntity<ErrorResponse> handleRecipeException(RecipeException ex) {
        logger.error("Recipe Exception: {} - {}", ex.getCode(), ex.getMessage());
        return buildErrorResponse(ex);
    }
//
//    // Gestion spécifique pour Comment
//    @ExceptionHandler(CommentException.class)
//    public ResponseEntity<ErrorResponse> handleCommentException(CommentException ex) {
//        logger.error("Comment Exception: {} - {}", ex.getCode(), ex.getMessage());
//        return buildErrorResponse(ex);
//    }
//
//    // Gestion spécifique pour Rating
//    @ExceptionHandler(RatingException.class)
//    public ResponseEntity<ErrorResponse> handleRatingException(RatingException ex) {
//        logger.error("Rating Exception: {} - {}", ex.getCode(), ex.getMessage());
//        return buildErrorResponse(ex);
//    }
//
    // Gestion spécifique pour Media Recipe
    @ExceptionHandler(MediaRecipeException.class)
    public ResponseEntity<ErrorResponse> handleMediaRecipeException(MediaRecipeException ex) {
        logger.error("Media Recipe Exception: {} - {}", ex.getCode(), ex.getMessage());
        return buildErrorResponse(ex);
    }
//
//    // Gestion spécifique pour Step
//    @ExceptionHandler(StepException.class)
//    public ResponseEntity<ErrorResponse> handleStepsException(StepException ex) {
//        logger.error("Steps Exception: {} - {}", ex.getCode(), ex.getMessage());
//        return buildErrorResponse(ex);
//    }

    // Gestion spécifique pour Categorie
    @ExceptionHandler(CategoryException.class)
    public ResponseEntity<ErrorResponse> handleCategoryException(CategoryException ex) {
        logger.error("Category Exception: {} - {}", ex.getCode(), ex.getMessage());
        return buildErrorResponse(ex);
    }

    // Gestion spécifique pour Ingredient
    @ExceptionHandler(IngredientException.class)
    public ResponseEntity<ErrorResponse> handleIngredientException(IngredientException ex) {
        logger.error("Ingredient Exception: {} - {}", ex.getCode(), ex.getMessage());
        return buildErrorResponse(ex);
    }
//
//    // Gestion spécifique pour Country
//    @ExceptionHandler(CountryException.class)
//    public ResponseEntity<ErrorResponse> handleCountryException(CountryException ex) {
//        logger.error("Country Exception: {} - {}", ex.getCode(), ex.getMessage());
//        return buildErrorResponse(ex);
//    }

    // Gestion spécifique pour Tag
    @ExceptionHandler(TagException.class)
    public ResponseEntity<ErrorResponse> handleTagException(TagException ex) {
        logger.error("Tag Exception: {} - {}", ex.getCode(), ex.getMessage());
        return buildErrorResponse(ex);
    }

    // Méthode utilitaire pour construire la réponse d'erreur
    private ResponseEntity<ErrorResponse> buildErrorResponse (BaseException ex){
        ErrorResponse error = new ErrorResponse(
                ex.getStatus(),
                ex.getCode(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, ex.getStatus());
    }

    // Gestion des exceptions non-gérées
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleProductException (Exception ex){
        logger.error("Exception non gérée: {}", ex.getMessage());

        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR",
                "Une erreur interne s'est produite",
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

