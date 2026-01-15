package fr.foodlyshare.foodlyshare.service;


import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.model.Role;
import fr.foodlyshare.foodlyshare.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class RoleService {

    private final Logger logger = LoggerFactory.getLogger(RoleService.class);

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @PostConstruct
    void init() {
        Map<RoleEnum, String> roleDescriptionMap = Map.of(
                RoleEnum.ADMIN, "Admin role",
                RoleEnum.MODERATOR, "Moderator role",
                RoleEnum.USER, "User role",
                RoleEnum.GUEST, "Guest role"
        );

        roleDescriptionMap.forEach((name, description) ->
                roleRepository.findByName(name).ifPresentOrElse(
                        role -> logger.info("Role already exists: {}", role),
                        () -> {
                            Role roleToCreate = new Role()
                                    .setRoleName(name)
                                    .setDescription(description)
                                    .setPermission(name.name());
                            roleRepository.save(roleToCreate);
                            logger.info("Created new role: {}", roleToCreate);
                        }
                )
        );
    }

    public Optional<Role> findByName(RoleEnum name) {
        return roleRepository.findByName(name);
    }
}
