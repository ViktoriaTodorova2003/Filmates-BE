package nl.fontys.s3.business.Converters;

import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.UserEntity;

public class UserConverter {
    public static User convert(UserEntity userEntity)
    {
        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .password(userEntity.getPassword())
                .build();
    }

    public static UserEntity convert(User user)
    {
        return UserEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .name(user.getName())
                .password(user.getPassword())
                .build();
    }
}
