package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.model.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findByToken(String token);
    void deleteByUser(User user);
    void deleteByExpirationDateBefore(LocalDateTime now);
}
