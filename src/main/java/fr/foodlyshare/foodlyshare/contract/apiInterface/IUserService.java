package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.user.RegisterUserDTO;
import fr.foodlyshare.foodlyshare.dto.user.UpdateUserDTO;
import fr.foodlyshare.foodlyshare.model.User;

import java.util.List;
import java.util.Optional;

/**
 * The type User service.
 */
public interface IUserService {

    User updateUser(Long id, UpdateUserDTO updateUserDTO);

    /**
     * Gets all users.
     *
     * @return the all users
     */
    List<User> getAllUsers();

    Optional<User> findByUsername(String username);

    User createAdministrator(RegisterUserDTO input);

//    /**
//     * Gets user by id.
//     *
//     * @param id the id
//     * @return the user by id
//     */
//    UserDTO getUserById(Long id);
//
//    /**
//     * Update user user dto.
//     *
//     * @param id      the id
//     * @param userDTO the user dto
//     * @return the user dto
//     */
//    UserDTO updateUser(Long id, UserDTO userDTO);
//
    /**
     * Delete user.
     *
     * @param id the id
     */
    Optional<User> deleteUser(Long id);

//    /**
//     * Change user role user dto.
//     *
//     * @param id      the id
//     * @param newRole the new role
//     * @return the user dto
//     */
//    UserDTO changeUserRole(Long id, RoleEnum newRole);
}
