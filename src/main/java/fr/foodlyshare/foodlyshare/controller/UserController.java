package fr.foodlyshare.foodlyshare.controller;


import fr.foodlyshare.foodlyshare.dto.category.CategoryResponseDTO;
import fr.foodlyshare.foodlyshare.dto.user.*;
import fr.foodlyshare.foodlyshare.model.Category;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.service.UserService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    @Transactional
    public ResponseEntity<UserResponseDTO> authenticatedUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Principal: " + authentication.getPrincipal());
        String username;
        if (authentication.getPrincipal() instanceof UserDetails userDetails) {
            username = userDetails.getUsername();
        } else {
            username = authentication.getPrincipal().toString();
        }
        Optional<User> userOpt = userService.findByUsername(username);
        if (userOpt.isPresent()) {
            UserResponseDTO dto = UserResponseDTO.fromUser(userOpt.get());
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/auth-status")
    public ResponseEntity<?> authStatus() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth.getPrincipal() instanceof String)) {
            return ResponseEntity.ok().body(Map.of(
                    "authenticated", true,
                    "username", auth.getName(),
                    "roles", auth.getAuthorities().stream()
                            .map(GrantedAuthority::getAuthority)
                            .collect(Collectors.toList())
            ));
        } else {
            return ResponseEntity.ok().body(Map.of(
                    "authenticated", false
            ));
        }
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserResponseDTO> response = users.stream()
            .map(UserResponseDTO::fromUser)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<UserResponseDTO> findUserById (@PathVariable Long id) {
        User user = userService.getUserById(id);
        UserResponseDTO response = UserResponseDTO.fromUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public User createAdministrator(@RequestBody RegisterUserDTO registerUserDTO) {
        return userService.createAdministrator(registerUserDTO);
    }

    @PutMapping("/me/update/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserDTO updateUserDTO) {
        User user = userService.updateUser(id, updateUserDTO);
        UserResponseDTO response = UserResponseDTO.fromUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/update-role/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    public ResponseEntity<UserResponseDTO> updateUserRole(@PathVariable Long id, @Valid @RequestBody UpdateUserRoleDTO updateUserRoleDTO) {
        User user = userService.updateUserRole(id, updateUserRoleDTO);
        UserResponseDTO response = UserResponseDTO.fromUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/me/{id}/update-avatar")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    public ResponseEntity<UpdateAvatarResponseDTO> updateAvatar (@PathVariable Long id, @RequestParam("file") @NotNull MultipartFile file) {
        User user = userService.updateAvatar(id, file);
        UpdateAvatarResponseDTO response = UpdateAvatarResponseDTO.fromUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/update-status/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    public ResponseEntity<UserResponseDTO> updateUserStatus(@PathVariable Long id, @Valid @RequestBody UpdateUserStatusDTO updateUserStatusDTO) {
        User user = userService.updateUserStatus(id, updateUserStatusDTO);
        UserResponseDTO response = UserResponseDTO.fromUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    public ResponseEntity<String> deleteUser (@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully");
    }
}

