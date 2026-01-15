package fr.foodlyshare.foodlyshare.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import static fr.foodlyshare.foodlyshare.constant.entities.UserConstant.*;

public record UpdateUserDTO(

    @Size(min = USERNAME_MIN_LENGTH, max = USERNAME_MAX_LENGTH, message = USERNAME_SIZE_MESSAGE)
    String username,

    @Size(max = NAME_MAX_LENGTH, message = NAME_SIZE_MESSAGE)
    String name,

    @Size(max = FIRST_NAME_MAX_LENGTH, message = FIRST_NAME_SIZE_MESSAGE)
    String firstName,

    @Size(max = EMAIL_MAX_LENGTH, message = EMAIL_SIZE_MESSAGE)
    @Pattern(regexp = EMAIL_REGEX_STRING, message = EMAIL_INVALID_MESSAGE)
    String email



) { }

