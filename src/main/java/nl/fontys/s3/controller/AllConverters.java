package nl.fontys.s3.controller;

import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.persistence.entity.UserEntity;

public class AllConverters {
    public static UserDTO mapUserEntityToUserDTO(UserEntity userEntity) {
        return UserDTO.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .build();
    }
}
