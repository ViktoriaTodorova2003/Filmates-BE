package nl.fontys.s3.business.Converters;

import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.RoleEntity;
import nl.fontys.s3.persistence.entity.RoleEnum;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserConverter {
    public User convert(UserEntity userEntity)
    {
        Set<RoleEnum> roles = new HashSet<>();
        for (RoleEntity roleEntity : userEntity.getUserRoles())
        {
            roles.add(roleEntity.getRole());
        }

        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .password(userEntity.getPassword())
                .roles(roles)
                .build();
    }

    public UserEntity convert(User user)
    {
        return UserEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .name(user.getName())
                .password(user.getPassword())
                //.userRoles()
                .build();
    }
}
