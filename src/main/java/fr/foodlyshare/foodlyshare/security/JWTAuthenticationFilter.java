package fr.foodlyshare.foodlyshare.security;

import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import fr.foodlyshare.foodlyshare.service.security.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.Arrays;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(JWTAuthenticationFilter.class);

    private static final String AUTH_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String ACCESS_TOKEN_COOKIE = "access_token";
    private static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final AuthenticationService authenticationService;
    private final HandlerExceptionResolver exceptionResolver;

    public JWTAuthenticationFilter(JwtService jwtService,
                                   UserDetailsService userDetailsService,
                                   @Lazy AuthenticationService authenticationService,
                                   @Qualifier("handlerExceptionResolver") HandlerExceptionResolver exceptionResolver) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.authenticationService = authenticationService;
        this.exceptionResolver = exceptionResolver;
    }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        try {
            String accessToken = extractToken(request, ACCESS_TOKEN_COOKIE);

            if (StringUtils.hasText(accessToken)) {
                if (!authenticateToken(accessToken, request)) {
                    log.debug("Access token expiré ou invalide, tentative de refresh...");
                    attemptRefresh(request, response);
                }
            } else {
                attemptRefresh(request, response);
            }

            filterChain.doFilter(request, response);

        } catch (Exception e) {
            log.error("Erreur lors du traitement du JWT", e);
            exceptionResolver.resolveException(request, response, null, e);
        }
    }

    private boolean authenticateToken(String token, HttpServletRequest request) {
        try {
            String username = jwtService.extractUsername(token);
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                if (jwtService.isTokenValid(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    log.debug("Utilisateur authentifié : {}", username);
                    return true;
                }
            }
        } catch (Exception e) {
            log.warn("JWT invalide ou malformé : {}", e.getMessage());
        }
        return false;
    }

    private void attemptRefresh(HttpServletRequest request, HttpServletResponse response) {
        try {
            String refreshToken = extractToken(request, REFRESH_TOKEN_COOKIE);

            if (StringUtils.hasText(refreshToken)) {
                boolean success = authenticationService.refreshAccessToken(refreshToken, response);
                if (success) {
                    log.debug("Access token rafraîchi via refresh token.");
                    String newAccessToken = extractTokenFromResponse(response, ACCESS_TOKEN_COOKIE);
                    if (StringUtils.hasText(newAccessToken)) {
                        authenticateToken(newAccessToken, request);
                    }
                } else {
                    log.warn("Refresh token invalide ou expiré, déconnexion nécessaire.");
                }
            }
        } catch (Exception e) {
            log.error("Erreur lors du rafraîchissement du token", e);
        }
    }

    private String extractToken(HttpServletRequest request, String cookieName) {
        if (ACCESS_TOKEN_COOKIE.equals(cookieName)) {
            String authHeader = request.getHeader(AUTH_HEADER);
            if (StringUtils.hasText(authHeader) && authHeader.startsWith(BEARER_PREFIX)) {
                return authHeader.substring(BEARER_PREFIX.length());
            }
        }

        if (request.getCookies() != null) {
            return Arrays.stream(request.getCookies())
                .filter(c -> cookieName.equals(c.getName()))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);
        }
        return null;
    }

    private String extractTokenFromResponse(HttpServletResponse response, String cookieName) {
        return Arrays.stream(response.getHeaders("Set-Cookie").toArray(new String[0]))
            .filter(c -> c.startsWith(cookieName + "="))
            .map(c -> c.split("=")[1].split(";")[0])
            .findFirst()
            .orElse(null);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.startsWith("/api/v1/auth/signup")
            || path.startsWith("/api/v1/auth/activate")
            || path.startsWith("/api/v1/auth/refresh")
            || "OPTIONS".equalsIgnoreCase(request.getMethod());
    }
}
