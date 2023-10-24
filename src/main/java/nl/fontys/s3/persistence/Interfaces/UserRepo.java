package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.domain.User;

public interface UserRepo {
    User getUserById(Integer id);

    User addUser(User newUser);

    boolean deleteUserById(Integer id);

    void editUser(Integer id, String newUsername, String newName, String newPassword);

    java.util.List<User> getUserList();
}
