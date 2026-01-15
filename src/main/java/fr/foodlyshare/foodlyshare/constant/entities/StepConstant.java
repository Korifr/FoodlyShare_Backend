package fr.foodlyshare.foodlyshare.constant.entities;

public class StepConstant {
    // Name
    public static final int NAME_MIN_LENGHT = 3;
    public static final int NAME_MAX_LENGHT = 100;
    public static final String NAME_NOT_BLANK_MESSAGE = "Le nom ne peut pas être vide";
    public static final String NAME_SIZE_MESSAGE = "Le nom doit contenir entre " + NAME_MIN_LENGHT + " et " + NAME_MAX_LENGHT + " caractères";

    // Description
    public static final int DESCRIPTION_MAX_LENGHT = 1000;
    public static final String DESCRIPTION_NOT_BLANK_MESSAGE = "La description ne peut pas être vide";
    public static final String DESCRIPTION_SIZE_MESSAGE = "La description doit contenir au maximum " + DESCRIPTION_MAX_LENGHT + " caractères";
}
