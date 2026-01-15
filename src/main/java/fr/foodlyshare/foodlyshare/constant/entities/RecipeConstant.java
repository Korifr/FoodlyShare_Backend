package fr.foodlyshare.foodlyshare.constant.entities;

import java.util.regex.Pattern;

public class RecipeConstant {

    // Titre
    public static final int TITLE_MIN_LENGTH = 3;
    public static final int TITLE_MAX_LENGTH = 100;
    public static final String TITLE_NOT_BLANK_MESSAGE = "Le titre ne peut pas être vide";
    public static final String TITLE_SIZE_MESSAGE = "Le titre doit contenir entre " + TITLE_MIN_LENGTH + " et " + TITLE_MAX_LENGTH + " caractères";

    // Description
    public static final int DESCRIPTION_MAX_LENGTH = 1000;
    public static final String DESCRIPTION_NOT_BLANK_MESSAGE = "La description ne peut pas être vide";
    public static final String DESCRIPTION_SIZE_MESSAGE = "La description doit contenir au maximum " + DESCRIPTION_MAX_LENGTH + " caractères";

    // Slug
    public static final int SLUG_MAX_LENGTH = 255;
    public static final String SLUG_NOT_BLANK_MESSAGE = "Le slug ne peut pas être vide";
    public static final String SLUG_SIZE_MESSAGE = "Le slug doit contenir au maximum " + SLUG_MAX_LENGTH + " caractères";
    public static final String SLUG_REGEX_STRING = "^[a-z0-9-]+$";
    public static final Pattern SLUG_PATTERN = Pattern.compile(SLUG_REGEX_STRING);
    public static final String SLUG_REGEX_MESSAGE = "Le slug doit contenir uniquement des lettres minuscules, des chiffres et des tirets";

    // Quantité de portion
    public static final int QUANTITY_PORTION_MIN_LENGTH = 1;
    public static final int QUANTITY_PORTION_MAX_LENGTH = 1000;
    public static final String QUANTITY_PORTION_NOT_BLANK_MESSAGE = "La quantité de portion ne peut pas être vide";
    public static final String QUANTITY_PORTION_SIZE_MESSAGE = "La quantité de portion doit contenir entre " + QUANTITY_PORTION_MIN_LENGTH + " et " + QUANTITY_PORTION_MAX_LENGTH + " caractères";

    // Temps de préparation
    public static final int PREPARATION_TIME_MIN_LENGTH = 1;
    public static final int PREPARATION_TIME_MAX_LENGTH = 1440;
    public static final String PREPARATION_TIME_NOT_BLANK_MESSAGE = "Le temps de préparation ne peut pas être vide";
    public static final String PREPARATION_TIME_SIZE_MESSAGE = "Le temps de préparation être entre " + PREPARATION_TIME_MIN_LENGTH + " et " + PREPARATION_TIME_MAX_LENGTH ;

    // Temps de cuisson
    public static final int COOKING_TIME_MIN_LENGTH = 1;
    public static final int COOKING_TIME_MAX_LENGTH = 1440;
    public static final String COOKING_TIME_NOT_BLANK_MESSAGE = "Le temps de cuisson ne peut pas être vide";
    public static final String COOKING_TIME_SIZE_MESSAGE = "Le temps de cuisson doit contenir entre " + COOKING_TIME_MIN_LENGTH + " et " + COOKING_TIME_MAX_LENGTH + " caractères";

    // Note moyenne
    public static final int AVERAGE_RATING_MIN_LENGTH = 1;
    public static final int AVERAGE_RATING_MAX_LENGTH = 5;
    public static final String AVERAGE_RATING_NOT_BLANK_MESSAGE = "La note moyenne ne peut pas être vide";
    public static final String AVERAGE_RATING_SIZE_MESSAGE = "La note moyenne doit contenir entre " + AVERAGE_RATING_MIN_LENGTH + " et " + AVERAGE_RATING_MAX_LENGTH + " caractères";
}
