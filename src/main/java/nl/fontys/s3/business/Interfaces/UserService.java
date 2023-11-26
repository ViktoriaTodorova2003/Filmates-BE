package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> getUserById(Long id);

    User saveClient(User user);

    User saveAdmin(User user);

    void deleteUser(Long id);

    User editUser(Long id, User user) throws Exception;

    List<User> getAllUsers();

}
