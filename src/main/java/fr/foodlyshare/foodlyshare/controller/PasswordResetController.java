package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.password.ForgotPasswordRequestDTO;
import fr.foodlyshare.foodlyshare.dto.password.PasswordResetResponseDTO;
import fr.foodlyshare.foodlyshare.dto.password.ResetPasswordRequestDTO;
import fr.foodlyshare.foodlyshare.service.PasswordResetService;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PasswordResetController {

        private static final Logger logger = LoggerFactory.getLogger(PasswordResetController.class);

        @Autowired
        private PasswordResetService passwordResetService;

        /**
         * Endpoint pour demander une réinitialisation de mot de passe
         */
        @PostMapping("/forgot-password")
        public ResponseEntity<PasswordResetResponseDTO> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDTO request,
            BindingResult bindingResult) {

            logger.info("Demande de réinitialisation de mot de passe pour l'email: {}", request.email());

            // Vérifier les erreurs de validation
            if (bindingResult.hasErrors()) {
                String errorMessage = bindingResult.getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .findFirst()
                    .orElse("Données invalides");

                return ResponseEntity.badRequest()
                    .body(PasswordResetResponseDTO.error(errorMessage));
            }

            try {
                PasswordResetResponseDTO response = passwordResetService.initiateForgotPassword(request);

                // Toujours renvoyer un 200 pour éviter l'énumération d'emails
                return ResponseEntity.ok(response);

            } catch (Exception e) {
                logger.error("Erreur lors de la demande de réinitialisation", e);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(PasswordResetResponseDTO.error("Une erreur inattendue s'est produite"));
            }
        }

        /**
         * Endpoint pour valider un token de réinitialisation
         */
        @GetMapping("/validate-reset-token")
        public ResponseEntity<PasswordResetResponseDTO> validateResetToken(
            @RequestParam @NotBlank String token) {

            logger.info("Validation du token de réinitialisation");

            try {
                PasswordResetResponseDTO response = passwordResetService.validateResetToken(token);

                HttpStatus status = response.success() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
                return ResponseEntity.status(status).body(response);

            } catch (Exception e) {
                logger.error("Erreur lors de la validation du token", e);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(PasswordResetResponseDTO.error("Erreur lors de la validation du token"));
            }
        }

        /**
         * Endpoint pour réinitialiser le mot de passe
         */
        @PostMapping("/reset-password")
        public ResponseEntity<PasswordResetResponseDTO> resetPassword(
            @Valid @RequestBody ResetPasswordRequestDTO request,
            BindingResult bindingResult) {

            logger.info("Tentative de réinitialisation de mot de passe avec token");

            // Vérifier les erreurs de validation
            if (bindingResult.hasErrors()) {
                String errorMessage = bindingResult.getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .findFirst()
                    .orElse("Données invalides");

                return ResponseEntity.badRequest()
                    .body(PasswordResetResponseDTO.error(errorMessage));
            }

            // Vérification supplémentaire des mots de passe
            if (!request.passwordsMatch()) {
                return ResponseEntity.badRequest()
                    .body(PasswordResetResponseDTO.error("Les mots de passe ne correspondent pas"));
            }

            try {
                PasswordResetResponseDTO response = passwordResetService.resetPassword(request);

                HttpStatus status = response.success() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
                return ResponseEntity.status(status).body(response);

            } catch (Exception e) {
                logger.error("Erreur lors de la réinitialisation du mot de passe", e);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(PasswordResetResponseDTO.error("Une erreur inattendue s'est produite"));
            }
        }

        /**
         * Endpoint pour obtenir les statistiques des tokens (admin seulement)
         */
        @GetMapping("/reset-statistics")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<Map<String, Object>> getResetStatistics() {

            logger.info("Récupération des statistiques de réinitialisation");

            try {
                PasswordResetService.TokenStatistics stats = passwordResetService.getTokenStatistics();

                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("tokensLast24Hours", stats.getTokensLast24Hours());
                response.put("tokensLastWeek", stats.getTokensLastWeek());

                return ResponseEntity.ok(response);

            } catch (Exception e) {
                logger.error("Erreur lors de la récupération des statistiques", e);

                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "Erreur lors de la récupération des statistiques");

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
            }
        }

        /**
         * Gestion globale des erreurs de validation
         */
        @ExceptionHandler(ValidationException.class)
        public ResponseEntity<PasswordResetResponseDTO> handleValidationException(ValidationException e) {
            logger.warn("Erreur de validation: {}", e.getMessage());
            return ResponseEntity.badRequest()
                .body(PasswordResetResponseDTO.error("Données de requête invalides"));
        }

        /**
         * Gestion globale des erreurs génériques
         */
        @ExceptionHandler(Exception.class)
        public ResponseEntity<PasswordResetResponseDTO> handleGenericException(Exception e) {
            logger.error("Erreur inattendue dans le contrôleur de réinitialisation", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(PasswordResetResponseDTO.error("Une erreur inattendue s'est produite"));
        }
    }
