package fr.foodlyshare.foodlyshare.constant.entities;

public class RatingConstant {
    // Rate
    public static final int RATE_MIN_LENGTH = 1;
    public static final int RATE_MAX_LENGTH = 5;
    public static final String RATE_NOT_BLANK_MESSAGE = "La note ne peut pas être vide";
    public static final String RATE_SIZE_MESSAGE = "La note doit contenir entre " + RATE_MIN_LENGTH + " et " + RATE_MAX_LENGTH + " caractères";
}
