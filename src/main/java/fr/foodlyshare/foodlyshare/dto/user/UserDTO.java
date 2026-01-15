package fr.foodlyshare.foodlyshare.dto.user;


import fr.foodlyshare.foodlyshare.constant.entities.UserConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public class UserDTO {

    @Size(min = UserConstant.USERNAME_MIN_LENGTH, max = UserConstant.USERNAME_MAX_LENGTH, message = UserConstant.USERNAME_SIZE_MESSAGE)
    @NotBlank(message = UserConstant.USERNAME_NOT_BLANK_MESSAGE)
    private String username;

    @Size(max = UserConstant.NAME_MAX_LENGTH, message = UserConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = UserConstant.NAME_NOT_BLANK_MESSAGE)
    private String name;

    @Size(max = UserConstant.FIRST_NAME_MAX_LENGTH, message = UserConstant.FIRST_NAME_SIZE_MESSAGE)
    @NotBlank(message = UserConstant.FIRST_NAME_NOT_BLANK_MESSAGE)
    private String firstName;

    @Size(max = UserConstant.EMAIL_MAX_LENGTH, message = UserConstant.EMAIL_SIZE_MESSAGE)
    @NotBlank(message = UserConstant.EMAIL_NOT_BLANK_MESSAGE)
    @Pattern(regexp = UserConstant.EMAIL_REGEX_STRING, message = UserConstant.EMAIL_INVALID_MESSAGE)
    private String email;

    @Size(min = UserConstant.PASSWORD_MIN_LENGTH, max = UserConstant.PASSWORD_MAX_LENGTH, message = UserConstant.PASSWORD_SIZE_MESSAGE)
    @NotBlank(message = UserConstant.PASSWORD_NOT_BLANK_MESSAGE)
    @Pattern(regexp = UserConstant.PASSWORD_REGEX_STRING, message = UserConstant.PASSWORD_REGEX_MESSAGE)
    private String password;

    @Size(max = UserConstant.DESCRIPTION_MAX_LENGTH, message = UserConstant.DESCRIPTION_SIZE_MESSAGE)
    private String description;

    @Size(max = UserConstant.PHOTO_MAX_LENGTH, message = UserConstant.PHOTO_SIZE_MESSAGE)
    private String photo;

    public UserDTO(String username, String name, String firstName, String email, String password, String description, String photo) {
        this.username = username;
        this.name = name;
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.description = description;
        this.photo = photo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
