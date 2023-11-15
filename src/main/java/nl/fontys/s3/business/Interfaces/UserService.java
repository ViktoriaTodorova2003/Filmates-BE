package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> getUserById(Long id);

    User saveUser(User user);

    void deleteUser(Long id);

   //User editUser(User user, Long id);
    List<User> getAllUsers();

}
