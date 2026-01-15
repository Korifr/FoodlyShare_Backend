package fr.foodlyshare.foodlyshare.constant.entities;

public class MeasuringUnitConstant {
    // Name
    public static final int NAME_MIN_LENGTH = 1;
    public static final int NAME_MAX_LENGTH = 50;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir entre " + NAME_MIN_LENGTH + " et " + NAME_MAX_LENGTH + " caractères";

    // Description
    public static final int DESCRIPTION_MAX_LENGTH = 1000;
    public static final String DESCRIPTION_NOT_BLANK_MESSAGE = "La description ne peut pas être vide";
    public static final String DESCRIPTION_SIZE_MESSAGE = "La description doit contenir au maximum " + DESCRIPTION_MAX_LENGTH + " caractères";
}
