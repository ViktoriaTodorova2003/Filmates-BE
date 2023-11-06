package nl.fontys.s3.persistence.Interfaces;


import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo {
    //boolean existsByUsername(String username);

    User getUserById(Integer id);

    User addUser(User newUser);

    boolean deleteUserById(Long id);

    void editUser(Long id, String newUsername, String newName, String newPassword);

    java.util.List<User> getUserList();
}
