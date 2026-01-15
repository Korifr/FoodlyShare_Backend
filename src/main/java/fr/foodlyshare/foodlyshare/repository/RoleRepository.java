package fr.foodlyshare.foodlyshare.repository;



import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Find by name optional.
     *
     * @param name the name
     * @return the optional
     */
    Optional<Role> findByName(RoleEnum name);

    /**
     * Exists by name boolean.
     *
     * @param name the name
     * @return the boolean
     */
    boolean existsByName(RoleEnum name);
}
