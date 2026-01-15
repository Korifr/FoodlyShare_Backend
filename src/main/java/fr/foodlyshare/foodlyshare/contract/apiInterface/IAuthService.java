//package fr.foodlyshare.foodlyshare.contract.//package fr.example.FoodlyShare.Contract;
//
///**
// * The type Auth service.
// */
//public interface IAuthService {
//    /**
//     * Login string.
//     *
//     * @param username le nom de l'utilisateur
//     * @param password le mot de passe de l'utilisateur
//     * @return un token en JWT
//     */
//    String login(String username, String password);
//
//    /**
//     * Logout.
//     *
//     * @param token le token de connexion
//     */
//    void logout(String token);
//
//    /**
//     * Register user dto.
//     *
//     * @param userDTO the user dto
//     * @return the user dto
//     */
//    UserDTO register(UserDTO userDTO);
//
//    /**
//     * Gets current user.
//     *
//     * @param token the token
//     * @return the current user
//     */
//    UserDTO getCurrentUser(String token);
//
//    /**
//     * Refresh token string.
//     *
//     * @param refreshToken the refresh token
//     * @return the string
//     */
//    String refreshToken(String refreshToken);
//
//    /**
//     * Forgot password.
//     *
//     * @param email the email
//     */
//    void forgotPassword(String email);
//
//    /**
//     * Reset password.
//     *
//     * @param resetToken  the reset token
//     * @param newPassword the new password
//     */
//    void resetPassword(String resetToken, String newPassword);
//}
