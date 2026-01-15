package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.dto.user.ActivateAccountResponseDTO;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.model.VerificationToken;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.repository.VerificationTokenRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;

@Service
@Transactional
public class VerificationTokenService {

    private static final int TOKEN_LENGTH = 32; // 256 bits
    private final SecureRandom secureRandom = new SecureRandom();

    @Autowired
    private VerificationTokenRepository tokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    /**
     * Génère et sauvegarde un token de vérification pour un utilisateur
     */
    public VerificationToken createToken(User user, int expiryHours) {
        String token = generateSecureToken();

        // Supprimer les anciens tokens pour ce user
        tokenRepository.deleteByUser(user);

        VerificationToken verificationToken = new VerificationToken(
            token,
            user,
            LocalDateTime.now().plusHours(expiryHours)
        );

        return tokenRepository.save(verificationToken);
    }

    /**
     * Supprime le token existant pour un utilisateur
     */
    public void deleteTokenForUser(User user) {
        tokenRepository.deleteByUser(user);
    }

    /**
     * Vérifie si le token est valide
     */
    public Optional<User> validateToken(String token) {
        return tokenRepository.findByToken(token)
            .filter(t -> t.getExpirationDate().isAfter(LocalDateTime.now()))
            .map(VerificationToken::getUser);
    }

    private String generateSecureToken() {
        byte[] tokenBytes = new byte[TOKEN_LENGTH];
        secureRandom.nextBytes(tokenBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }

    /**
     * Active le compte si le token est valide
     */
    public ActivateAccountResponseDTO activateAccount(String token) {
        return validateToken(token)
            .map(user -> {
                user.setStatus(StatusEnum.ACTIVE);
                userRepository.save(user);
                deleteTokenForUser(user);
                emailService.sendActivationSuccessEmail(user);
                return new ActivateAccountResponseDTO(true, "✅ Compte activé avec succès !");
            })
            .orElse(new ActivateAccountResponseDTO(false, "❌ Token invalide ou expiré"));
    }
}
