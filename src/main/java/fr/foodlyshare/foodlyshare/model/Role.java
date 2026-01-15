package fr.foodlyshare.foodlyshare.model;


import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

/**
 * The type Authority.
 */
@Entity
@Table(name = "fs_roles")
public  class Role extends AbstractBaseEntity {

    @Column(name = "role_name", nullable = false, unique = true)
    @Enumerated(EnumType.STRING)
    private RoleEnum name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "permission", nullable = false)
    private String permission;

    @OneToMany (mappedBy = "role", cascade = CascadeType.MERGE, orphanRemoval = true)
    private Set<User> users = new HashSet<>();

    public Role(){};

    public Role(RoleEnum name, String description, String permission) {
        super();
        this.name = name;
        this.description = description;
        this.permission = permission;
    }

    public void addUser(User user) {
        users.add(user);
        user.setRoles(this);
    }


    public void removeUser(User user) {
        users.remove(user);
        user.setRoles(null);  // Assurez-vous que cette ligne est compatible avec votre logique métier
    }

    public RoleEnum getRoleName() {
        return name;
    }

    public Role setRoleName(RoleEnum name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Role setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getPermission() {
        return permission;
    }

    public Role setPermission(String permission) {
        this.permission = permission;
        return this;
    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }
}
