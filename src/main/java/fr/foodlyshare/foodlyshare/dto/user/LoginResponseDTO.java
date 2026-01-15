package fr.foodlyshare.foodlyshare.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginResponseDTO(
        @JsonProperty("access_token")
        String token,

        @JsonProperty("expires_in")
        long expiresIn,

        @JsonProperty("user_info")
        UserResponseDTO user
) {}
