package fr.foodlyshare.foodlyshare.controller;


import fr.foodlyshare.foodlyshare.dto.user.*;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.service.VerificationTokenService;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import fr.foodlyshare.foodlyshare.service.security.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final String REFRESH_TOKEN_COOKIE_NAME = "refresh_token";

    private final JwtService jwtService;
    private final AuthenticationService authenticationService;
    private final VerificationTokenService verificationTokenService;
    private final UserDetailsService userDetailsService;


    public AuthController(JwtService jwtService, AuthenticationService authenticationService, VerificationTokenService verificationTokenService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.verificationTokenService = verificationTokenService;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> register (
            @Valid @RequestBody RegisterUserDTO registerUserDTO) {

        User registeredUser = authenticationService.signup(registerUserDTO);

        return ResponseEntity.ok(UserResponseDTO.fromUser(registeredUser));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(
            @Valid @RequestBody LoginUserDTO loginUserDto,
            HttpServletResponse response) {

        User user = authenticationService.authenticate(loginUserDto);

        // Génération et stockage des tokens dans des cookies HttpOnly
        String jwtToken = authenticationService.createTokensAndSetCookies(user, response);

        // Utilisation de record pour la construction d'objets
        LoginResponseDTO responseBody = new LoginResponseDTO(
                jwtToken,
                jwtService.getExpirationTime(),
                UserResponseDTO.fromUser(user)
        );

        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/activate")
    public ResponseEntity<ActivateAccountResponseDTO> activateAccount(@RequestBody ActivateAccountDTO dto) {
        ActivateAccountResponseDTO response = verificationTokenService.activateAccount(dto.token());
        return ResponseEntity.ok(response);
    }



    /**
     * Endpoint pour rafraîchir le token d'accès
     *
     * @param request la requête HTTP contenant le cookie de refresh token
     * @return 200 OK si réussi, 401 Unauthorized sinon
     */
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(HttpServletRequest request) {
        // Lire le refresh token depuis le cookie
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return ResponseEntity.status(401).body("Refresh token manquant");

        String refreshToken = Arrays.stream(cookies)
            .filter(c -> c.getName().equals("refresh_token"))
            .map(Cookie::getValue)
            .findFirst()
            .orElse(null);

        if (refreshToken == null) return ResponseEntity.status(401).body("Refresh token manquant");

        try {
            if (!StringUtils.hasText(refreshToken)) {
                return ResponseEntity.status(401).body("Refresh token manquant");
            }

            String username = jwtService.extractUsername(refreshToken);

            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if (!jwtService.isTokenValid(refreshToken, userDetails)) {
                return ResponseEntity.status(401).body("Refresh token invalide");
            }

            String newAccessToken = jwtService.generateToken(userDetails);

            return ResponseEntity.ok(Map.of("access_token", newAccessToken));

        } catch (ExpiredJwtException e) {
            return ResponseEntity.status(401).body("Refresh token expiré");
        } catch (MalformedJwtException e) {
            return ResponseEntity.status(401).body("Refresh token invalide");
        }
    }

    /**
     * Endpoint pour se déconnecter (invalider les tokens)
     *
     * @param response la réponse HTTP pour supprimer les cookies
     * @return 200 OK si réussi
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response) {
        boolean loggedOut = authenticationService.logout(response);

        if (loggedOut) {
            return ResponseEntity.ok().body("Logged out successfully");
        } else {
            return ResponseEntity.ok().body("No active session to log out");
        }
    }

    /**
     * Extrait le refresh token de la requête HTTP
     *
     * @param request la requête HTTP
     * @return le refresh token s'il existe, null sinon
     */
    private String extractRefreshTokenFromRequest(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            return Arrays.stream(cookies)
                    .filter(cookie -> REFRESH_TOKEN_COOKIE_NAME.equals(cookie.getName()))
                    .findFirst()
                    .map(Cookie::getValue)
                    .orElse(null);
        }

        return null;
    }
}
