package fr.foodlyshare.foodlyshare.dto.user;

import fr.foodlyshare.foodlyshare.constant.OnlineStatus;
import fr.foodlyshare.foodlyshare.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public record UserPrincipal(
    String username,
    String password,
    Collection<? extends GrantedAuthority> authorities,
    OnlineStatus onlineStatus
) implements UserDetails {

    public UserPrincipal(User user) {
        this(
            user.getUsername(),
            user.getPassword(),
            List.of(() -> "ROLE_" + user.getRoles().getRoleName().name()),
            user.getOnlineStatus()
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof UserPrincipal other)) return false;
        return Objects.equals(username, other.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }

    @Override
    public String toString() {
        return "UserPrincipal{" +
            "username='" + username + '\'' +
            ", roles=" + authorities +
            ", onlineStatus=" + onlineStatus +
            '}';
    }
}
