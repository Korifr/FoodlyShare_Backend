package fr.foodlyshare.foodlyshare.dto.user;

import org.springframework.web.multipart.MultipartFile;

public record UpdateAvatarDTO(
    MultipartFile avatar
) {}
