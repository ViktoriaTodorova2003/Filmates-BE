package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;

public interface UserService {
    UserDTO getUser(Integer id);

    User createUser(CreateUserRequest request);

    boolean deleteUser(Integer id);

    User editUser(UpdateUserRequest request);

    User editFields(UpdateUserRequest request, User user);

    UserRepo getUserRepo();
}
