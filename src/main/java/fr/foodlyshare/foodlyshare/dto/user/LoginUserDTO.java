package fr.foodlyshare.foodlyshare.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;

import fr.foodlyshare.foodlyshare.constant.entities.UserConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record LoginUserDTO(
        @NotBlank(message = UserConstant.USERNAME_NOT_BLANK_MESSAGE)
        String identifier,

        @NotBlank(message = UserConstant.PASSWORD_NOT_BLANK_MESSAGE)
        @Size(min = UserConstant.PASSWORD_MIN_LENGTH, max = UserConstant.PASSWORD_MAX_LENGTH, message = UserConstant.PASSWORD_SIZE_MESSAGE)
        @Pattern(regexp = UserConstant.PASSWORD_REGEX_STRING, message = UserConstant.PASSWORD_REGEX_MESSAGE)
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        String password) {}
