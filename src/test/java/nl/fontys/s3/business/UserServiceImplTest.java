package nl.fontys.s3.business;


import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
//import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.mockito.Mockito.*;


public class UserServiceImplTest {
    UserRepository userRepository = mock(UserRepository.class);
    UserServiceImpl userServiceImpl = new UserServiceImpl(userRepository);
    private final Long validId = 1L;
    private final Long invalidId = 99L;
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
    public void read_getUserByIdSuccessfully() {
        //arrange
        when(userRepository.findById(validId)).thenReturn(Optional.of(userEntity));

        //act
        UserEntity actualUser = userServiceImpl.getUser(validId);

        //assert
        Assertions.assertEquals(validId, actualUser.getId());
        Assertions.assertEquals(validUsername, actualUser.getUsername());
        Assertions.assertEquals(validPassword, actualUser.getPassword());
        Assertions.assertEquals(validName, actualUser.getName());
        verify(userRepository).findById(validId);

    }

    @Test
    public void read_getUserByIdNull() {
        //arrange
        when(userRepository.findById(invalidId)).thenReturn(Optional.empty());

        //act
        UserEntity actualUser = userServiceImpl.getUser(invalidId);

        //assert
        Assertions.assertNull(actualUser);
        verify(userRepository).findById(invalidId);
    }

    @Test
    public void create_AddUserSuccessfully() {

    }
}
