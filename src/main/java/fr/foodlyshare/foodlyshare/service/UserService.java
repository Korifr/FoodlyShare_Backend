package fr.foodlyshare.foodlyshare.service;


import fr.foodlyshare.foodlyshare.constant.OnlineStatus;
import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.contract.apiInterface.IUserService;
import fr.foodlyshare.foodlyshare.dto.user.RegisterUserDTO;
import fr.foodlyshare.foodlyshare.dto.user.UpdateUserDTO;
import fr.foodlyshare.foodlyshare.dto.user.UpdateUserRoleDTO;
import fr.foodlyshare.foodlyshare.dto.user.UpdateUserStatusDTO;
import fr.foodlyshare.foodlyshare.exception.role.RoleNotFoundException;
import fr.foodlyshare.foodlyshare.exception.user.UserAvatarNotFound;
import fr.foodlyshare.foodlyshare.exception.user.UserNotFoundException;
import fr.foodlyshare.foodlyshare.model.Role;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.repository.RoleRepository;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.*;


@Service
public class UserService implements IUserService {
    // Constantes pour les noms des cookies
    private static final String ACCESS_TOKEN_COOKIE_NAME = "access_token";
    private static final String REFRESH_TOKEN_COOKIE_NAME = "refresh_token";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    private final Set<String> forbiddenUsernames = new HashSet<>();

    public UserService(UserRepository userRepository, RoleRepository roleRepository, RoleService roleService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }


    @PostConstruct
    void init() throws IOException {

        ClassPathResource ressource = new ClassPathResource("forbidden_username.txt");
        String content = new String(FileCopyUtils.copyToByteArray(ressource.getInputStream()), StandardCharsets.UTF_8);
            for (String line : content.split("\\r?\\n")) {
                forbiddenUsernames.add(line.toLowerCase().trim());
            }

        RegisterUserDTO userDto = new RegisterUserDTO("Admin","admin@email.com","ykCU?I2Dt#CHwHE7");

        if (forbiddenUsernames.contains(userDto.username().toLowerCase())) {
            throw new RuntimeException("Nom d'utilisateur interdit : " + userDto.username());
        }

        Optional<Role> optionalRole = roleService.findByName(RoleEnum.ADMIN);
        Optional<User> optionalUser = userRepository.findByEmail(userDto.email());

        if (optionalRole.isEmpty() || optionalUser.isPresent()) {
            return;
        }

        var user = new User()
                .setUsername(userDto.username())
                .setEmail(userDto.email())
                .setPassword(passwordEncoder.encode(userDto.password()))
                .setRoles(optionalRole.get())
                .setStatus(StatusEnum.ACTIVE);

        userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, UpdateUserDTO updateUserDTO) {

        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Utilisateur non trouvé"));

        String currentUsername = AuthenticationService.getCurrentUsername();

        if (!existingUser.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez modifier que votre propre compte.");
        }

        // Mettre à jour les champs si nécessaire
        if (updateUserDTO.username() != null && !updateUserDTO.username().equals(existingUser.getUsername())) {
            existingUser.setUsername(updateUserDTO.username());
        }

        if (updateUserDTO.name() != null && !updateUserDTO.name().equals(existingUser.getName())) {
            existingUser.setName(updateUserDTO.name());
        }

        if (updateUserDTO.firstName() != null && !updateUserDTO.firstName().equals(existingUser.getFirstName())) {
            existingUser.setFirstName(updateUserDTO.firstName());
        }

        if (updateUserDTO.email() != null && !updateUserDTO.email().equals(existingUser.getEmail())) {
            existingUser.setEmail(updateUserDTO.email());
        }

        return userRepository.save(existingUser);

    }

    public User updateUserStatus(Long id, UpdateUserStatusDTO updateUserStatusDTO) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Utilisateur non trouvé"));

        if (updateUserStatusDTO.status() != null && !updateUserStatusDTO.status().equals(existingUser.getStatus())) {
            existingUser.setStatus(updateUserStatusDTO.status());
        }

        return userRepository.save(existingUser);
    }

    public User updateUserRole(Long id, UpdateUserRoleDTO updateUserRoleDTO) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Utilisateur non trouvé"));

        if (updateUserRoleDTO.role() != null) {
            Role roleEntity = roleRepository.findByName(updateUserRoleDTO.role())
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));

            existingUser.setRoles(roleEntity);
        }

        return userRepository.save(existingUser);
    }

    private String[] saveFileAndGetPaths(MultipartFile file) {
        try {
            String uploadDir = "uploads/users";
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            String photoPath = filePath.toAbsolutePath().toString();
            String cloudPathPhoto = "/uploads/users/" + fileName;

            return new String[]{photoPath, cloudPathPhoto};

        } catch (IOException e) {
            throw new UserAvatarNotFound("Erreur lors de l’enregistrement de l’avatar : " + e.getMessage());
        }
    }

    public User updateAvatar(Long userId, MultipartFile file) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("Utilisateur non trouvé"));

        // Enregistrement du fichier
        String[] paths = saveFileAndGetPaths(file);
        String photoPath = paths[0];
        String cloudPathPhoto = paths[1];

        // Mise à jour de l'utilisateur
        user.setPhotoPath(photoPath); // chemin local si nécessaire
        user.setCloudPathPhoto(cloudPathPhoto); // url pour le front

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }


    @Override
    public User createAdministrator(RegisterUserDTO input) {
        Optional<Role> optionalRole = roleService.findByName(RoleEnum.ADMIN);

        if (optionalRole.isEmpty()) {
            return null;
        }

        var user = new User()
                .setUsername(input.username())
                .setEmail(input.email())
                .setPassword(passwordEncoder.encode(input.password()))
                .setRoles(optionalRole.get())
                .setStatus(StatusEnum.ACTIVE);

        return userRepository.save(user);
    }


    public User getUserByUsername(String username) {
        return findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
    }

    @Override
    public Optional<User> deleteUser(Long id) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        userRepository.delete(existingUser);

        return Optional.of(existingUser);
    }

    /**
     * Sauvegarde le token de rafraîchissement pour un utilisateur
     *
     * @param user l'utilisateur
     * @param refreshTokenId l'identifiant du token
     * @param expirationTime la date d'expiration
     */
    public void saveRefreshToken(User user, String refreshTokenId, LocalDateTime expirationTime) {
        user.setRefreshTokenId(refreshTokenId);
        user.setRefreshTokenExpiration(expirationTime);
        userRepository.save(user);
    }

    /**
     * Invalide le token de rafraîchissement d'un utilisateur
     *
     * @param username le nom d'utilisateur
     * @return true si l'invalidation a réussi, false sinon
     */
    public boolean invalidateRefreshToken(String username) {
        return findByUsername(username)
                .map(user -> {
                    user.setRefreshTokenId(null);
                    user.setRefreshTokenExpiration(null);
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Supprime les cookies d'authentification
     *
     * @param response la réponse HTTP
     */
    public void clearAuthCookies(HttpServletResponse response) {
        // Créer et ajouter un cookie expiré pour access_token
        ResponseCookie accessCookie = ResponseCookie.from(ACCESS_TOKEN_COOKIE_NAME, "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        // Créer et ajouter un cookie expiré pour refresh_token
        ResponseCookie refreshCookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE_NAME, "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, accessCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());
    }

    /**
     * Déconnecte un utilisateur en invalidant son token et en supprimant les cookies
     *
     * @param response la réponse HTTP
     * @return true si la déconnexion a réussi, false sinon
     */
    public boolean logout(HttpServletResponse response) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof UserDetails userDetails) {

                Optional<User> optionalUser = findByUsername(userDetails.getUsername());
                if (optionalUser.isPresent()) {
                    User user = optionalUser.get();
                    user.setOnlineStatus(OnlineStatus.OFFLINE);
                    userRepository.save(user);

                }

                // Invalider le refresh token
                invalidateRefreshToken(userDetails.getUsername());

                // Supprimer les cookies
                clearAuthCookies(response);

                // Nettoyer le contexte de sécurité
                SecurityContextHolder.clearContext();

                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}
