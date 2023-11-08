package nl.fontys.s3.business.Impl;


import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.DTO.UserDTOMapper;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.junit.Test;

import java.util.Optional;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class UserServiceImplTest {
    private final Long validId = 1L;
    private final String validName = "Ana";
    private final String validUsername = "ana";
    private final String validPassword = "12345";

    private final UserEntity userEntity = UserEntity.builder()
            .id(validId)
            .username(validUsername)
            .password(validPassword)
            .name(validName)
            .build();

    @Test
    void read_getUserByIdSuccessfully() {
        //arrange
        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.findById(validId)).thenReturn(Optional.of(userEntity));
        UserDTOMapper userDtoMapper = new UserDTOMapper();
        UserServiceImpl userServiceImpl = new UserServiceImpl(userRepository, userDtoMapper);

        //act
        //UserDTO actualUser = userServiceImpl.getUser(validId);

        //assert

    }
}
