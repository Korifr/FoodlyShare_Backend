package fr.foodlyshare.foodlyshare.dto.password;

public record PasswordResetResponseDTO(

    boolean success,
    String message,
    String token

) {
    public static PasswordResetResponseDTO success(String message) {
        return new PasswordResetResponseDTO(true, message, null);
    }

    public static PasswordResetResponseDTO error(String message) {
        return new PasswordResetResponseDTO(false, message, null);
    }

    public static PasswordResetResponseDTO tokenValidation(boolean valid, String message) {
        return new PasswordResetResponseDTO(valid, message, null);
    }
}
