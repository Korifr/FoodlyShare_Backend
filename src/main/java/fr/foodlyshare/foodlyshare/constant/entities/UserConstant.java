package fr.foodlyshare.foodlyshare.constant.entities;

import java.util.regex.Pattern;

public class UserConstant {
    // Nom d'utilisateur
    public static final int USERNAME_MIN_LENGTH = 3;
    public static final int USERNAME_MAX_LENGTH = 50;
    public static final String USERNAME_NOT_BLANK_MESSAGE = "Le nom d'utilisateur ne peut pas être vide";
    public static final String USERNAME_SIZE_MESSAGE = "Le nom d'utilisateur doit contenir entre " + USERNAME_MIN_LENGTH + " et " + USERNAME_MAX_LENGTH + " caractères";

    // Name
    public static final int NAME_MAX_LENGTH = 100;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir au maximum " + NAME_MAX_LENGTH + " caractères";

    // First Name
    public static final int FIRST_NAME_MAX_LENGTH = 100;
    public static final String FIRST_NAME_NOT_BLANK_MESSAGE = "Le prénom ne peut pas être vide";
    public static final String FIRST_NAME_SIZE_MESSAGE = "Le prénom doit contenir au maximum " + FIRST_NAME_MAX_LENGTH + " caractères";

    // Email
    public static final int EMAIL_MAX_LENGTH = 50;
    public static final String EMAIL_REGEX_STRING = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    public static final Pattern EMAIL_REGEX = Pattern.compile(EMAIL_REGEX_STRING);
    public static final String EMAIL_NOT_BLANK_MESSAGE = "L'email ne peut pas être vide";
    public static final String EMAIL_SIZE_MESSAGE = "L'email doit contenir au maximum " + EMAIL_MAX_LENGTH + " caractères";
    public static final String EMAIL_INVALID_MESSAGE = "L'email doit contenir un format valide";

    // Password
    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 255;
    public static final String PASSWORD_NOT_BLANK_MESSAGE = "Le mot de passe ne peut pas être vide";
    public static final String PASSWORD_SIZE_MESSAGE = "Le mot de passe doit contenir entre " + PASSWORD_MIN_LENGTH + " et " + PASSWORD_MAX_LENGTH + " caractères";
    public static final String PASSWORD_REGEX_STRING = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
    public static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX_STRING);
    public static final String PASSWORD_REGEX_MESSAGE = "Le mot de passe doit contenir au moins une lettre majuscule, une lettre minuscule, un chiffre et un caractère spécial";

    // Description
    public static final int DESCRIPTION_MAX_LENGTH = 1000;
    public static final String DESCRIPTION_SIZE_MESSAGE = "La description doit contenir au maximum " + DESCRIPTION_MAX_LENGTH + " caractères";

    // Photo
    public static final int PHOTO_MAX_LENGTH = 255;
    public static final String PHOTO_SIZE_MESSAGE = "Le lien de la photo doit contenir au maximum " + PHOTO_MAX_LENGTH + " caractères";
}
