package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.dto.password.ForgotPasswordRequestDTO;
import fr.foodlyshare.foodlyshare.dto.password.PasswordResetResponseDTO;
import fr.foodlyshare.foodlyshare.dto.password.ResetPasswordRequestDTO;
import fr.foodlyshare.foodlyshare.model.PasswordResetToken;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.repository.PasswordResetTokenRepository;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;

@Service
@Transactional
public class PasswordResetService {

    private static final Logger logger = LoggerFactory.getLogger(PasswordResetService.class);
    private static final int TOKEN_LENGTH = 32;
    private static final int MAX_REQUESTS_PER_HOUR = 3;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${app.password-reset.token-expiry-hours:24}")
    private int tokenExpiryHours;

    private final SecureRandom secureRandom = new SecureRandom();

    /**
     * Initie le processus de réinitialisation de mot de passe
     */
    public PasswordResetResponseDTO initiateForgotPassword(ForgotPasswordRequestDTO request) {
        try {
            Optional<User> userOpt = userRepository.findByEmail(request.email());

            if (userOpt.isEmpty()) {
                // Ne pas révéler si l'email existe ou non pour des raisons de sécurité
                logger.warn("Tentative de réinitialisation pour un email inexistant: {}", request.email());
                return PasswordResetResponseDTO.success("Si cette adresse email existe, un lien de réinitialisation a été envoyé.");
            }

            User user = userOpt.get();

            // Vérifier les tentatives récentes pour éviter le spam
            if (hasExceededRequestLimit(user)) {
                logger.warn("Trop de tentatives de réinitialisation pour l'utilisateur: {}", user.getEmail());
                return PasswordResetResponseDTO.error("Trop de tentatives récentes. Veuillez patienter avant de réessayer.");
            }

            // Supprimer les anciens tokens de cet utilisateur
            tokenRepository.deleteByUser(user);

            // Générer un nouveau token sécurisé
            String token = generateSecureToken();
            PasswordResetToken resetToken = new PasswordResetToken(token, user, tokenExpiryHours);

            tokenRepository.save(resetToken);

            // Envoyer l'email
            emailService.sendPasswordResetEmail(user, token);

            logger.info("Token de réinitialisation généré pour l'utilisateur: {}", user.getEmail());

            return PasswordResetResponseDTO.success("Si cette adresse email existe, un lien de réinitialisation a été envoyé.");

        } catch (Exception e) {
            logger.error("Erreur lors de l'initiation de la réinitialisation de mot de passe", e);
            return PasswordResetResponseDTO.error("Une erreur est survenue. Veuillez réessayer plus tard.");
        }
    }

    /**
     * Valide un token de réinitialisation
     */
    @Transactional(readOnly = true)
    public PasswordResetResponseDTO validateResetToken(String token) {
        try {
            if (token == null || token.trim().isEmpty()) {
                return PasswordResetResponseDTO.tokenValidation(false, "Token manquant");
            }

            Optional<PasswordResetToken> resetTokenOpt = tokenRepository.findValidToken(token, LocalDateTime.now());

            if (resetTokenOpt.isEmpty()) {
                logger.warn("Tentative d'utilisation d'un token invalide ou expiré: {}", token);
                return PasswordResetResponseDTO.tokenValidation(false, "Token invalide ou expiré");
            }

            PasswordResetToken resetToken = resetTokenOpt.get();

            if (!resetToken.isValid()) {
                logger.warn("Tentative d'utilisation d'un token non valide: {}", token);
                return PasswordResetResponseDTO.tokenValidation(false, "Token invalide ou déjà utilisé");
            }

            return PasswordResetResponseDTO.tokenValidation(true, "Token valide");

        } catch (Exception e) {
            logger.error("Erreur lors de la validation du token", e);
            return PasswordResetResponseDTO.tokenValidation(false, "Erreur lors de la validation");
        }
    }

    /**
     * Réinitialise le mot de passe avec le token
     */
    public PasswordResetResponseDTO resetPassword(ResetPasswordRequestDTO request) {
        try {
            // Vérifier que les mots de passe correspondent
            if (!request.passwordsMatch()) {
                return PasswordResetResponseDTO.error("Les mots de passe ne correspondent pas");
            }

            // Trouver le token valide
            Optional<PasswordResetToken> resetTokenOpt = tokenRepository.findValidToken(request.token(), LocalDateTime.now());

            if (resetTokenOpt.isEmpty()) {
                logger.warn("Tentative de réinitialisation avec un token invalide: {}", request.token());
                return PasswordResetResponseDTO.error("Token invalide ou expiré");
            }

            PasswordResetToken resetToken = resetTokenOpt.get();

            if (!resetToken.isValid()) {
                logger.warn("Tentative de réinitialisation avec un token non valide: {}", request.token());
                return PasswordResetResponseDTO.error("Token invalide ou déjà utilisé");
            }

            User user = resetToken.getUser();

            if (passwordEncoder.matches(request.newPassword(), user.getPassword())) {
                logger.warn("Tentative de réinitialisation avec le vieux mot de passe: {}", request.newPassword());
                return PasswordResetResponseDTO.error("Le mot de passe saisi est le vieux mot de passe");
            }

            // Encoder le nouveau mot de passe
            String encodedPassword = passwordEncoder.encode(request.newPassword());
            user.setPassword(encodedPassword);

            // Mettre à jour la date de dernière modification du mot de passe si elle existe
            if (user.getPasswordLastModified() != null) {
                user.setPasswordLastModified(LocalDateTime.now());
            }

            userRepository.save(user);

            // Marquer le token comme utilisé
            resetToken.markAsUsed();
            tokenRepository.save(resetToken);

            // Supprimer tous les autres tokens de cet utilisateur
            tokenRepository.deleteByUser(user);

            // Envoyer un email de confirmation
            emailService.sendPasswordResetConfirmationEmail(user);

            logger.info("Mot de passe réinitialisé avec succès pour l'utilisateur: {}", user.getEmail());

            return PasswordResetResponseDTO.success("Mot de passe réinitialisé avec succès");

        } catch (Exception e) {
            logger.error("Erreur lors de la réinitialisation du mot de passe", e);
            return PasswordResetResponseDTO.error("Une erreur est survenue lors de la réinitialisation");
        }
    }

    /**
     * Vérifie si l'utilisateur a dépassé la limite de demandes
     */
    private boolean hasExceededRequestLimit(User user) {
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
        return tokenRepository.hasUserRequestedResetSince(user, oneHourAgo);
    }

    /**
     * Génère un token sécurisé
     */
    private String generateSecureToken() {
        byte[] tokenBytes = new byte[TOKEN_LENGTH];
        secureRandom.nextBytes(tokenBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }

    /**
     * Nettoyage automatique des tokens expirés (toutes les heures)
     */
    @Scheduled(fixedRate = 3600000) // 1 heure = 3600000ms
    public void cleanupExpiredTokens() {
        try {
            LocalDateTime now = LocalDateTime.now();

            // Supprimer les tokens expirés
            tokenRepository.deleteExpiredTokens(now);

            // Supprimer les tokens utilisés plus anciens que 7 jours
            LocalDateTime sevenDaysAgo = now.minusDays(7);
            tokenRepository.deleteUsedTokensOlderThan(sevenDaysAgo);

            logger.info("Nettoyage des tokens expirés effectué");

        } catch (Exception e) {
            logger.error("Erreur lors du nettoyage des tokens expirés", e);
        }
    }

    /**
     * Obtient des statistiques sur les tokens (pour monitoring)
     */
    @Transactional(readOnly = true)
    public TokenStatistics getTokenStatistics() {
        try {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime oneDayAgo = now.minusDays(1);
            LocalDateTime oneWeekAgo = now.minusDays(7);

            long tokensLast24h = tokenRepository.findTokensCreatedBetween(oneDayAgo, now).size();
            long tokensLastWeek = tokenRepository.findTokensCreatedBetween(oneWeekAgo, now).size();

            return new TokenStatistics(tokensLast24h, tokensLastWeek);

        } catch (Exception e) {
            logger.error("Erreur lors de la récupération des statistiques", e);
            return new TokenStatistics(0, 0);
        }
    }

    /**
     * Classe interne pour les statistiques
     */
    public static class TokenStatistics {
        private final long tokensLast24Hours;
        private final long tokensLastWeek;

        public TokenStatistics(long tokensLast24Hours, long tokensLastWeek) {
            this.tokensLast24Hours = tokensLast24Hours;
            this.tokensLastWeek = tokensLastWeek;
        }

        public long getTokensLast24Hours() {
            return tokensLast24Hours;
        }

        public long getTokensLastWeek() {
            return tokensLastWeek;
        }
    }
    
}
