package fr.foodlyshare.foodlyshare.service.security;


import fr.foodlyshare.foodlyshare.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {


    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        // Détecter si c'est un email ou un username
        if (login.contains("@")) {
            return userRepository.findByEmail(login)
                    .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
        } else {
            return userRepository.findByUsername(login)
                    .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
        }
    }

}
