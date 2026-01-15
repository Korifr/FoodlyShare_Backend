package fr.foodlyshare.foodlyshare.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;

import fr.foodlyshare.foodlyshare.constant.OnlineStatus;
import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.model.User;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

public record UserResponseDTO(
    Long id,
    String username,
    String email,
    String firstName,
    String name,
    String photoPath,
    String cloudPathPhoto,
    StatusEnum status,
    OnlineStatus onlineStatus,
    @JsonProperty("roles")
        List<String> authorities
    // TODO problème de mapping a gérer plus tard, je retoture la liste de string au lieu de l'objet role



) {
    public static UserResponseDTO fromUser(User user) {
        List<String> roles = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getName(),
                user.getPhotoPath(),
                user.getCloudPathPhoto(),
                user.getStatus(),
                user.getOnlineStatus(),
                user.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList()

        );
    }
}

