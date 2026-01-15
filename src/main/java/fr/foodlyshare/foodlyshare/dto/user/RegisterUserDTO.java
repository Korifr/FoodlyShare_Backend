package fr.foodlyshare.foodlyshare.dto.user;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import fr.foodlyshare.foodlyshare.constant.entities.UserConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RegisterUserDTO (

        @Size(min = UserConstant.USERNAME_MIN_LENGTH, max = UserConstant.USERNAME_MAX_LENGTH, message = UserConstant.USERNAME_SIZE_MESSAGE)
        @NotBlank(message = UserConstant.USERNAME_NOT_BLANK_MESSAGE)
        String username,

        @Size(max = UserConstant.EMAIL_MAX_LENGTH, message = UserConstant.EMAIL_SIZE_MESSAGE) @NotBlank(message = UserConstant.EMAIL_NOT_BLANK_MESSAGE) @Pattern(regexp = UserConstant.EMAIL_REGEX_STRING, message = UserConstant.EMAIL_INVALID_MESSAGE)
        String email,

        @Size(min = UserConstant.PASSWORD_MIN_LENGTH, max = UserConstant.PASSWORD_MAX_LENGTH, message = UserConstant.PASSWORD_SIZE_MESSAGE)
        @NotBlank(message = UserConstant.PASSWORD_NOT_BLANK_MESSAGE)
        @Pattern(regexp = UserConstant.PASSWORD_REGEX_STRING, message = UserConstant.PASSWORD_REGEX_MESSAGE)
        String password
) {}





