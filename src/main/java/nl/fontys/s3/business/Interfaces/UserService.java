package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.entity.UserEntity;

import java.util.List;

public interface UserService {
    UserEntity getUser(Long id);

    UserEntity createUser(CreateUserRequest request);

    void deleteUser(Long id);

   void editUser(Long id, CreateUserRequest request);

    /*    void editFields(UpdateUserRequest request, User user);*/

    List<UserEntity> getAll();

}
