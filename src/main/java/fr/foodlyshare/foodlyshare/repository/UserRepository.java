package fr.foodlyshare.foodlyshare.repository;


import fr.foodlyshare.foodlyshare.constant.RoleEnum;
import fr.foodlyshare.foodlyshare.constant.StatusEnum;
import fr.foodlyshare.foodlyshare.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * The interface User repository.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);


    List<User> findByRoleName(@Param("name") RoleEnum name);

    List<User> findByStatus(@Param("status") StatusEnum status);
}
