package fr.foodlyshare.foodlyshare.configuration;


import fr.foodlyshare.foodlyshare.security.JWTAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final AuthenticationProvider authenticationProvider;
    private final JWTAuthenticationFilter jwtAuthenticationFilter;
    private final CorsConfigurationSource corsConfigurationSource;

    public SecurityConfig(
            JWTAuthenticationFilter jwtAuthenticationFilter,
            AuthenticationProvider authenticationProvider,
            CorsConfigurationSource corsConfigurationSource) {
        this.authenticationProvider = authenticationProvider;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.corsConfigurationSource = corsConfigurationSource; // Injecté depuis CorsConfig
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfigurationSource)) // Utilise le bean injecté
                .authorizeHttpRequests(auth ->
                        auth
                                // Endpoints publics
                                .requestMatchers("upload/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()
                                .requestMatchers(HttpMethod.OPTIONS, "/api/v1/auth/**").permitAll()
                                .requestMatchers("/auth/**", "/api/v1/auth/**").permitAll()
                                .requestMatchers("/api/public/**").permitAll()

                                // Endpoints Users
                                .requestMatchers(HttpMethod.POST,"/api/v1/user/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/user/me/**").authenticated()
                                .requestMatchers(HttpMethod.PUT,"/api/v1/user/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/user/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/user/**").permitAll()


                                // Endpoints Recettes
                                .requestMatchers(HttpMethod.POST,"/api/v1/recipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/recipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.GET,"/api/v1/recipe/**").permitAll()
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/recipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PATCH,"/api/v1/recipe/restore/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PATCH,"/api/v1/recipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")


                                // Endpoints Ingredient
                                .requestMatchers(HttpMethod.POST,"/api/v1/ingredient/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/ingredient/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/ingredient/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/ingredient/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")


                                // Endpoints Category
                                .requestMatchers(HttpMethod.POST,"/api/v1/category/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/category/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/category/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/category/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints Country
                                .requestMatchers(HttpMethod.POST,"/api/v1/country/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/country/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/country/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/country/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints Tag
                                .requestMatchers(HttpMethod.POST,"/api/v1/tag/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/tag/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/tag/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/tag/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints Comment
                                .requestMatchers(HttpMethod.POST,"/api/v1/comment/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/comment/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/comment/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.GET,"/api/v1/comment/**").permitAll()

                                // Endpoints Rating
                                .requestMatchers(HttpMethod.POST,"/api/v1/rating/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/rating/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/rating/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.GET,"/api/v1/rating/**").permitAll()


                                // Endpoints Media
                                .requestMatchers(HttpMethod.POST,"/api/v1/mediarecipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/mediarecipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/mediarecipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.GET,"/api/v1/mediarecipe/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints Step
                                .requestMatchers(HttpMethod.POST,"/api/v1/step/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/step/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/step/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")
                                .requestMatchers(HttpMethod.GET,"/api/v1/step/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints Unit
                                .requestMatchers(HttpMethod.POST,"/api/v1/measuringunit/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/measuringunit/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/measuringunit/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR")
                                .requestMatchers(HttpMethod.GET,"/api/v1/measuringunit/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER")

                                // Endpoints de diagnostic
                                .requestMatchers("/actuator/health", "/error").permitAll()
                                // Pour le refresh token et le logout
                                .requestMatchers("/api/v1/auth/refresh", "/api/v1/auth/logout").permitAll()
                                .anyRequest().authenticated())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(401);
                            response.setContentType("application/json");
                            response.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"" + authException.getMessage() + "\"}");
                        })
                )
                .build();
    }

}

