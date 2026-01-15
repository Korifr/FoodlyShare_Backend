package fr.foodlyshare.foodlyshare.dto.user;

import fr.foodlyshare.foodlyshare.model.User;

public record UpdateAvatarResponseDTO(
    Long id,
    String username,
    String photoPath,
    String cloudPathPhoto
) {
    public static UpdateAvatarResponseDTO fromUser(User user) {
        return new UpdateAvatarResponseDTO(
            user.getId(),
            user.getUsername(),
            user.getPhotoPath(),
            user.getCloudPathPhoto()
        );
    }
}
