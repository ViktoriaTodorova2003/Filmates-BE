package nl.fontys.s3.controller;

import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.RequestsAndResponses.CreateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.CreateUserResponse;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.UserEntity;

public class AllConverters {
    public static UserDTO mapUserEntityToUserDTO(UserEntity userEntity) {
        return UserDTO.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .build();
    }

    public static User mapUserEntityToUser(UserEntity userEntity) {
        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .password(userEntity.getPassword())
                .build();
    }

    public static User convertToUser(CreateUserRequest request)
    {
        return User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();
    }

    public static CreateUserResponse convertToResponse(User user)
    {
        return CreateUserResponse.builder()
                .id(user.getId())
                .build();
    }
}
