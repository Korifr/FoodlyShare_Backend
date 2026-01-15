package fr.foodlyshare.foodlyshare.service.security;


import fr.foodlyshare.foodlyshare.constant.OnlineStatus;
import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.dto.user.LoginUserDTO;
import fr.foodlyshare.foodlyshare.dto.user.RegisterUserDTO;
import fr.foodlyshare.foodlyshare.model.Role;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.model.VerificationToken;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.service.RoleService;
import fr.foodlyshare.foodlyshare.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import fr.foodlyshare.foodlyshare.service.EmailService;
import fr.foodlyshare.foodlyshare.service.VerificationTokenService;
import org.springframework.util.FileCopyUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class AuthenticationService {

    // Constantes pour les noms des cookies
    private static final String ACCESS_TOKEN_COOKIE_NAME = "access_token";
    private static final String REFRESH_TOKEN_COOKIE_NAME = "refresh_token";

    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final EmailService emailService;
    private final VerificationTokenService verificationTokenService;

    private final Set<String> forbiddenUsernames = new HashSet<>();

    public AuthenticationService(
            UserRepository userRepository,
            RoleService roleService,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserService userService,
            EmailService emailService,
            VerificationTokenService verificationTokenService
    ) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
        this.emailService = emailService;
        this.verificationTokenService = verificationTokenService;
    }

    @PostConstruct
    public void loadForbiddenUsernames() throws IOException {
        ClassPathResource resource = new ClassPathResource("forbidden_username.txt");
        String content = new String(FileCopyUtils.copyToByteArray(resource.getInputStream()), StandardCharsets.UTF_8);
        for (String line : content.split("\\r?\\n")) {
            forbiddenUsernames.add(line.toLowerCase().trim());
        }
    }

    // Méthode pour récupérer le nom d'utilisateur de l'utilisateur connecté
    public static String getCurrentUsername() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();
        } else {
            return principal.toString();
        }
    }


    public User signup(RegisterUserDTO input) {

        // Vérification du username
        if (forbiddenUsernames.contains(input.username().toLowerCase())) {
            throw new RuntimeException("Nom d'utilisateur interdit : " + input.username());
        }

        if (userRepository.existsByEmail(input.email())) {
            throw new RuntimeException("Le mail est deja utilisé.");
        }

        if (userRepository.existsByUsername(input.username())) {
            throw new RuntimeException("Le pseudo est deja utilisé.");
        }

        Optional<Role> optionalRole = roleService.findByName(RoleEnum.USER);

        if (optionalRole.isEmpty()) {
            return null;
        }

        var user = new User()
                .setUsername(input.username())
                .setEmail(input.email())
                .setPassword(passwordEncoder.encode(input.password()))
                .setRoles(optionalRole.get())
                .setStatus(StatusEnum.INACTIVE);

        User savedUser = userRepository.save(user);

        // Création du token de confirmation
        VerificationToken token = verificationTokenService.createToken(savedUser, 24);

        // Envoi de l'email de confirmation
        emailService.sendAccountConfirmationEmail(savedUser, token.getToken());

        return savedUser;
    }

    public User authenticate(LoginUserDTO loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.identifier(),
                        loginRequest.password()
                )
        );

        User user;
        if (loginRequest.identifier().contains("@")) {
            user = userRepository.findByEmail(loginRequest.identifier())
                    .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
        } else {
            user = userRepository.findByUsername(loginRequest.identifier())
                    .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
        }

        // 🔴 Bloquer la connexion si le compte est encore inactif
        if (user.getStatus() == StatusEnum.INACTIVE) {
            throw new RuntimeException("Votre compte n’est pas encore activé. Vérifiez vos emails.");
        }

        // Si le compte est actif, on peut marquer comme "connecté" ou mettre un flag
        if (user.getStatus() == StatusEnum.ACTIVE) {
            // ex: user.setOnline(true); userRepository.save(user);
        }

        // Marquer l'utilisateur comme connecté
        if (user.getStatus() == StatusEnum.ACTIVE) {
            user.setOnlineStatus(OnlineStatus.ONLINE);
            userRepository.save(user);
        }

        return user;
    }

    /**
     * Génère les tokens JWT et les enregistre dans les cookies
     *
     * @param userDetails détails de l'utilisateur
     * @param response réponse HTTP pour définir les cookies
     * @return l'access token généré
     */
    public String createTokensAndSetCookies(UserDetails userDetails, HttpServletResponse response) {
        String accessToken = jwtService.generateToken(userDetails);

        // Générer un ID unique pour le refresh token
        String tokenId = jwtService.generateRefreshTokenId();
        String refreshToken = jwtService.generateRefreshToken(userDetails, tokenId);

        // Sauvegarder le refresh token ID pour l'utilisateur
        if (userDetails.getUsername() != null) {
            userRepository.findByUsername(userDetails.getUsername())
                    .ifPresent(user -> {
                        LocalDateTime expirationDateTime = LocalDateTime.now().plusSeconds(jwtService.getRefreshExpirationTime() / 1000);
                        user.setRefreshTokenId(tokenId);
                        user.setRefreshTokenExpiration(expirationDateTime);
                        userRepository.save(user);
                    });
        }

        // Créer le cookie pour l'access token
        ResponseCookie accessTokenCookie = ResponseCookie.from(ACCESS_TOKEN_COOKIE_NAME, accessToken)
                .httpOnly(true)
                .secure(true) // À définir sur true en production avec HTTPS
                .path("/")
                .maxAge(jwtService.getAccessTokenDuration().getSeconds())
                .sameSite("Strict")
                .build();

        // Créer le cookie pour le refresh token
        ResponseCookie refreshTokenCookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE_NAME, refreshToken)
                .httpOnly(true)
                .secure(true) // À définir sur true en production avec HTTPS
                .path("/")
                .maxAge(jwtService.getRefreshTokenDuration().getSeconds())
                .sameSite("Strict")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, accessTokenCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

        return accessToken;
    }

    /**
     * Rafraîchit l'access token à partir du refresh token
     *
     * @param refreshToken le refresh token
     * @param response la réponse HTTP pour définir les cookies
     * @return true si le refresh a réussi, false sinon
     */
    public boolean refreshAccessToken(String refreshToken, HttpServletResponse response) {
        try {
            // Vérifier que le token est valide
            if (!jwtService.isTokenValid(refreshToken)) {
                return false;
            }

            // Extraire le username et le tokenId
            String username = jwtService.extractUsername(refreshToken);
            String tokenId = jwtService.extractTokenId(refreshToken);

            // Vérifier que l'utilisateur existe et que son token est valide
            return userRepository.findByUsername(username)
                    .filter(user -> tokenId.equals(user.getRefreshTokenId()) &&
                            user.getRefreshTokenExpiration() != null &&
                            user.getRefreshTokenExpiration().isAfter(LocalDateTime.now()))
                    .map(user -> {
                        // Créer un nouveau token et mettre à jour le cookie
                        UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                                .username(user.getUsername())
                                .password(user.getPassword())
                                .authorities(user.getRoles().getRoleName().name())
                                .build();

                        String newAccessToken = jwtService.generateToken(userDetails);

                        // Créer le cookie pour le nouvel access token
                        ResponseCookie accessTokenCookie = ResponseCookie.from(ACCESS_TOKEN_COOKIE_NAME, newAccessToken)
                                .httpOnly(true)
                                .secure(true)
                                .path("/")
                                .maxAge(jwtService.getAccessTokenDuration().getSeconds())
                                .sameSite("Strict")
                                .build();

                        response.addHeader(HttpHeaders.SET_COOKIE, accessTokenCookie.toString());

                        return true;
                    })
                    .orElse(false);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Déconnecte l'utilisateur en invalidant son refresh token et en supprimant les cookies
     *
     * @param response la réponse HTTP
     * @return true si la déconnexion a réussi
     */
    public boolean logout(HttpServletResponse response) {
        return userService.logout(response);
    }

}
