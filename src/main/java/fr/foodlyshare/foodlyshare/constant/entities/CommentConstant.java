package fr.foodlyshare.foodlyshare.constant.entities;

public class CommentConstant {

    // Name
    public static final int NAME_MIN_LENGTH = 3;
    public static final int NAME_MAX_LENGTH = 100;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir entre " + NAME_MIN_LENGTH + " et " + NAME_MAX_LENGTH + " caractères";

    // Content
    public static final int CONTENT_MIN_LENGTH = 10;
    public static final int CONTENT_MAX_LENGTH = 1000;
    public static final String CONTENT_NOT_BLANK_MESSAGE = "Le contenu ne peut pas être vide";
    public static final String CONTENT_SIZE_MESSAGE = "Le contenu doit contenir entre " + CONTENT_MIN_LENGTH + " et " + CONTENT_MAX_LENGTH + " caractères";
}
