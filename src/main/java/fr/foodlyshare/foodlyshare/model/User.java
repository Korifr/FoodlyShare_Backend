package fr.foodlyshare.foodlyshare.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import fr.foodlyshare.foodlyshare.constant.OnlineStatus;
import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * The type User.
 */
@SQLDelete(sql = "UPDATE fs_users SET delete_at = NOW() WHERE id = ?")
@Where(clause = "delete_at IS NULL")
@Table(name = "fs_users")
@Entity
public class User extends AbstractBaseEntity implements UserDetails {

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "name")
    private String name;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable = false)

    private String password;

    @Column(name = "description")
    private String description;

    @Column(name = "photo_path")
    private String photoPath;

    @Column(name = "cloud_path_photo")
    private String cloudPathPhoto;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusEnum status = StatusEnum.INACTIVE;

    @Column(name = "online_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private OnlineStatus onlineStatus = OnlineStatus.OFFLINE;

    @Column(name = "delete_at")
    private LocalDateTime deleteAt;

    @Column(name = "refresh_token_id")
    private String refreshTokenId;

    @CreationTimestamp
    @Column(name = "refresh_token_expiration")
    private LocalDateTime refreshTokenExpiration;

    @Column(name = "password_last_modified")
    private LocalDateTime passwordLastModified;


    // Un user peut avoir plusieurs recettes
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Recipe> recipe;

    // Un utilisateur peut avoir plusieurs notes
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Rating> rating;

    // Un utilisateur peut avoir plusieurs commentaires
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Comment> comment;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "role_id",
            referencedColumnName = "id",
            nullable = false
    )
    private Role role;

    public User(){};

    public User(String username, String name, String firstName, String email, String password, String description, String photoPath, String cloudPathPhoto, StatusEnum status, OnlineStatus onlineStatus, LocalDateTime deleteAt, String refreshTokenId, LocalDateTime refreshTokenExpiration, LocalDateTime passwordLastModified,Role role) {
        super();
        this.username = username;
        this.name = name;
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.description = description;
        this.photoPath = photoPath;
        this.cloudPathPhoto = cloudPathPhoto;
        this.status = status != null ? status : StatusEnum.INACTIVE;
        this.onlineStatus = onlineStatus != null ? onlineStatus : OnlineStatus.OFFLINE;
        this.deleteAt = deleteAt;
        this.refreshTokenId = refreshTokenId;
        this.refreshTokenExpiration = refreshTokenExpiration;
        this.passwordLastModified = passwordLastModified;
        this.role = role;
    }

    public User setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public User setEmail(String email) {
        this.email = email;
        return this;
    }

    public User setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public User setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
        return this;
    }

    public String getCloudPathPhoto() { return cloudPathPhoto; }

    public User setCloudPathPhoto(String cloudPathPhoto) {
        this.cloudPathPhoto = cloudPathPhoto;
        return this;
    }

    public LocalDateTime getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(LocalDateTime deleteAt) {
        this.deleteAt = deleteAt;
    }

    public String getRefreshTokenId() {
        return refreshTokenId;
    }

    public void setRefreshTokenId(String refreshTokenId) {
        this.refreshTokenId = refreshTokenId;
    }

    public LocalDateTime getRefreshTokenExpiration() {
        return refreshTokenExpiration;
    }

    public void setRefreshTokenExpiration(LocalDateTime refreshTokenExpiration) {
        this.refreshTokenExpiration = refreshTokenExpiration;
    }

    public LocalDateTime getPasswordLastModified() { return passwordLastModified; }
    public User setPasswordLastModified(LocalDateTime passwordLastModified) {
        this.passwordLastModified = passwordLastModified; return this;
    }


    public Role getRoles() {
        return role;
    }

    public User setRoles(Role role) {
        this.role = role;
        return this;
    }

    public List<Recipe> getRecipes() {
        return recipe;
    }

    public void setRecipes(List<Recipe> recipe) {
        this.recipe = recipe;
    }

    public List<Rating> getRatings() {
        return rating;
    }

    public void setRatings(List<Rating> rating) {
        this.rating = rating;
    }

    public List<Comment> getComments() {
        return comment;
    }

    public void setComments(List<Comment> comment) {
        this.comment = comment;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public OnlineStatus getOnlineStatus() { return onlineStatus; }

    public User setOnlineStatus(OnlineStatus onlineStatus) {
        this.onlineStatus = onlineStatus;
        return this;
    }

    public User setStatus(StatusEnum status) {
        this.status = status;
        return this;
    }

    //modifier
    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.getRoleName().name()));
    }

    @Override
    @JsonIgnore
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + getId() +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", password='[PROTECTED]'" + '\'' +
                ", role=" + role +
                ", createdAt=" + getCreatedAt() +
                ", updatedAt=" + getUpdatedAt() +
                '}';
    }
}
