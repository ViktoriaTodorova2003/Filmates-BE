package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.entity.UserEntity;

public interface UserService {
    UserDTO getUser(Long id);

    User createUser(CreateUserRequest request);

    boolean deleteUser(Long id);

    //User editUser(UpdateUserRequest request);

    User editFields(UpdateUserRequest request, User user);

    UserRepo getUserRepo();
    //User mapUserEntityToUser(UserEntity userEntity);
}
