package fr.foodlyshare.foodlyshare.constant.entities;

public class TagConstant {
    // Name
    public static final int NAME_MIN_LENGTH = 3;
    public static final int NAME_MAX_LENGTH = 50;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir entre " + NAME_MIN_LENGTH + " et " + NAME_MAX_LENGTH + " caractères";
}
