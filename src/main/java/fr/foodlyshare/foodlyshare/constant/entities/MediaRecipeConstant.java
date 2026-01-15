package fr.foodlyshare.foodlyshare.constant.entities;

public class MediaRecipeConstant {
    // Name
    public static final int NAME_MIN_LENGTH = 3;
    public static final int NAME_MAX_LENGTH = 100;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir entre " + NAME_MIN_LENGTH + " et " + NAME_MAX_LENGTH + " caractères";

    // Description
    public static final int DESCRIPTION_MAX_LENGTH = 1000;
    public static final String DESCRIPTION_NOT_BLANK_MESSAGE = "La description ne peut pas être vide";
    public static final String DESCRIPTION_SIZE_MESSAGE = "La description doit contenir au maximum " + DESCRIPTION_MAX_LENGTH + " caractères";

    // Pour mediaPath (chemin local)
    public static final long MEDIA_PATH_MAX_SIZE = 5 * 1024 * 1024; // taille max du fichier (5 Mo)
    public static final int MEDIA_PATH_MAX_LENGTH = 255; // taille max de la chaîne (chemin)
    public static final String MEDIA_PATH_NOT_BLANK_MESSAGE = "Le chemin local de l'image ne peut pas être vide";
    public static final String MEDIA_PATH_SIZE_MESSAGE = "Le chemin local de l'image doit contenir au maximum " + MEDIA_PATH_MAX_LENGTH + " caractères";
    public static final String MEDIA_PATH_TYPE_MESSAGE = "Le format de l'image locale doit être PNG, JPG ou JPEG";

    // Pour cloudPath (chemin distant/cloud)
    public static final int CLOUD_PATH_MAX_LENGTH = 255; // taille max de la chaîne (url)
    public static final String CLOUD_PATH_NOT_BLANK_MESSAGE = "Le chemin cloud de l'image ne peut pas être vide";
    public static final String CLOUD_PATH_SIZE_MESSAGE = "Le chemin cloud de l'image doit contenir au maximum " + CLOUD_PATH_MAX_LENGTH + " caractères";
    public static final String CLOUD_PATH_TYPE_MESSAGE = "Le format de l'image cloud doit être PNG, JPG ou JPEG";

}
