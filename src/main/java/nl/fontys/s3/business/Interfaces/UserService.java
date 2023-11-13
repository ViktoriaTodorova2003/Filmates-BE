package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.domain.User;

import java.util.List;

public interface UserService {
    User getUserById(Long id);

    User createUser(User user);

    void deleteUser(Long id);

   //void editUser(Long id, CreateUserRequest request);
    List<User> getAllUsers();

}
