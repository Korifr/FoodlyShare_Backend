package fr.foodlyshare.foodlyshare.constant;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RoleEnum {
    GUEST("ROLE_GUEST"),
    USER("ROLE_USER"),
    MODERATOR("ROLE_MODERATOR"),
    ADMIN("ROLE_ADMIN");

    private final String authority;

    RoleEnum(String authority) {
        this.authority = authority;
    }

    @JsonValue
    public String getAuthority() {
        return authority;
    }

    @JsonCreator
    public static RoleEnum fromString(String value) {
        for (RoleEnum role : RoleEnum.values()) {
            if (role.authority.equals(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Invalid role: " + value);
    }
}
