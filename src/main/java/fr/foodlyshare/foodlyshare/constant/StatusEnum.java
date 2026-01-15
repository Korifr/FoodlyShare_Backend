package fr.foodlyshare.foodlyshare.constant;

public enum StatusEnum {
    INACTIVE,   // compte créé mais pas encore confirmé par email
    ACTIVE,     // compte activé et utilisable
    SUSPENDED,  // banni ou désactivé temporairement
    DELETED     // supprimé/archivé
}
