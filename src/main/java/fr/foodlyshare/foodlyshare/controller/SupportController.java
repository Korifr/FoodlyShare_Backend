package fr.foodlyshare.foodlyshare.controller;


import fr.foodlyshare.foodlyshare.dto.support.BugReportDTO;
import fr.foodlyshare.foodlyshare.exception.user.UserNotFoundException;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.service.EmailService;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/support")
public class SupportController {

    private final EmailService emailService;
    private final UserRepository userRepository;

    public SupportController(EmailService emailService, UserRepository userRepository, AuthenticationService authenticationService) {
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    private String getCurrentUsername() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();
        } else {
            return principal.toString();
        }
    }

    @PostMapping("/bug-report")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    public void sendBugReport (@RequestBody BugReportDTO bugReportDTO) {
        String username = getCurrentUsername();
        User user = userRepository.findByUsername(username).
            orElseThrow(() -> new UserNotFoundException("User not found"));
        emailService.sendBugReportEmail(user, bugReportDTO.subject(), bugReportDTO.message());
    }
}
