package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.PasswordResetToken;
import fr.foodlyshare.foodlyshare.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    /**
     * Trouve un token par sa valeur
     */
    Optional<PasswordResetToken> findByToken(String token);

    /**
     * Trouve le token actif d'un utilisateur (non utilisé et non expiré)
     */
    @Query("SELECT p FROM PasswordResetToken p WHERE p.user = :user AND p.used = false AND p.expiryDate > :now")
    Optional<PasswordResetToken> findActiveTokenByUser(@Param("user") User user, @Param("now") LocalDateTime now);

    /**
     * Trouve tous les tokens d'un utilisateur
     */
    List<PasswordResetToken> findByUser(User user);

    /**
     * Trouve un token valide (non utilisé et non expiré)
     */
    @Query("SELECT p FROM PasswordResetToken p WHERE p.token = :token AND p.used = false AND p.expiryDate > :now")
    Optional<PasswordResetToken> findValidToken(@Param("token") String token, @Param("now") LocalDateTime now);

    /**
     * Supprime tous les tokens d'un utilisateur
     */
    @Modifying
    @Query("DELETE FROM PasswordResetToken p WHERE p.user = :user")
    void deleteByUser(@Param("user") User user);

    /**
     * Supprime tous les tokens expirés
     */
    @Modifying
    @Query("DELETE FROM PasswordResetToken p WHERE p.expiryDate < :now")
    void deleteExpiredTokens(@Param("now") LocalDateTime now);

    /**
     * Supprime tous les tokens utilisés plus anciens que la date spécifiée
     */
    @Modifying
    @Query("DELETE FROM PasswordResetToken p WHERE p.used = true AND p.usedAt < :cutoffDate")
    void deleteUsedTokensOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);

    /**
     * Marque un token comme utilisé
     */
    @Modifying
    @Query("UPDATE PasswordResetToken p SET p.used = true, p.usedAt = :usedAt WHERE p.token = :token")
    void markTokenAsUsed(@Param("token") String token, @Param("usedAt") LocalDateTime usedAt);

    /**
     * Compte les tokens actifs pour un utilisateur
     */
    @Query("SELECT COUNT(p) FROM PasswordResetToken p WHERE p.user = :user AND p.used = false AND p.expiryDate > :now")
    long countActiveTokensByUser(@Param("user") User user, @Param("now") LocalDateTime now);

    /**
     * Trouve les tokens qui vont expirer bientôt (pour notification ou nettoyage)
     */
    @Query("SELECT p FROM PasswordResetToken p WHERE p.used = false AND p.expiryDate BETWEEN :now AND :soonExpiry")
    List<PasswordResetToken> findTokensExpiringSoon(@Param("now") LocalDateTime now, @Param("soonExpiry") LocalDateTime soonExpiry);

    /**
     * Trouve les tokens créés dans un intervalle de temps (pour statistiques)
     */
    @Query("SELECT p FROM PasswordResetToken p WHERE p.createdAt BETWEEN :startDate AND :endDate")
    List<PasswordResetToken> findTokensCreatedBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * Vérifie si un utilisateur a demandé un reset récemment (pour éviter le spam)
     */
    @Query("SELECT COUNT(p) > 0 FROM PasswordResetToken p WHERE p.user = :user AND p.createdAt > :since")
    boolean hasUserRequestedResetSince(@Param("user") User user, @Param("since") LocalDateTime since);
}
