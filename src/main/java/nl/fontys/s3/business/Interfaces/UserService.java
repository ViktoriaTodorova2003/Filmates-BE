package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.RequestsAndResponses.CreateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.CreateUserResponse;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.UserEntity;

import java.util.List;

public interface UserService {
    UserEntity getUser(Long id);

    User createUser(User user);

    UserEntity saveNewUser(User user);

    void deleteUser(Long id);

   void editUser(Long id, CreateUserRequest request);

    /*    void editFields(UpdateUserRequest request, User user);*/

    List<UserEntity> getAll();

}
