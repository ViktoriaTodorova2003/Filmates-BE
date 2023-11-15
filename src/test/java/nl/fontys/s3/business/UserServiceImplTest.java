package nl.fontys.s3.business;


import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.business.Converters.UserConverter;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.mockito.Mockito.*;


public class UserServiceImplTest {
    UserRepository userRepository = mock(UserRepository.class);
    UserConverter userConverter = mock(UserConverter.class);
    UserServiceImpl userServiceImpl = new UserServiceImpl(userConverter, userRepository);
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

    private final User exampleUser = User.builder()
            .id(validId)
            .username(validUsername)
            .password(validPassword)
            .name(validName)
            .build();

    @Test
    public void read_getUserByIdSuccessfully() {
        //arrange
        when(userRepository.findById(validId)).thenReturn(Optional.of(userEntity));
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);

        //act
        Optional<User> actualUserOptional = userServiceImpl.getUserById(validId);

        //assert
        Assertions.assertTrue(actualUserOptional.isPresent());
        User actualUser = actualUserOptional.get();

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
        Optional<User> actualUserOptional = userServiceImpl.getUserById(invalidId);

        //assert
        //Assertions.assertNull(actualUserOptional);
        Assertions.assertFalse(actualUserOptional.isPresent());
        verify(userRepository).findById(invalidId);
    }

    @Test
    public void create_CreateUserSuccessfully() {
        //arrange
        when(userRepository.save(userEntity)).thenReturn(userEntity);
        when(userConverter.convert(exampleUser)).thenReturn(userEntity);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);

        //act
        User actualUser = userServiceImpl.saveUser(exampleUser);

        //assert
        Assertions.assertEquals(validId, actualUser.getId());
        Assertions.assertEquals(exampleUser.getId(), actualUser.getId());
        Assertions.assertEquals(exampleUser.getUsername(), actualUser.getUsername());
        Assertions.assertEquals(exampleUser.getPassword(), actualUser.getPassword());
        Assertions.assertEquals(exampleUser.getName(), actualUser.getName());
        verify(userRepository).save(userEntity);
    }

    /*@Test
    public void create_CreateUserSuccessfully() {
        //arrange
        when(userRepository.save(userEntity)).thenReturn(userEntity);

        //act
        UserEntity actualUser = userServiceImpl.createUser(userEntity);

        //assert
        Assertions.assertEquals(userEntity.getId(), actualUser.getId());
        Assertions.assertEquals(userEntity.getUsername(), actualUser.getUsername());
        Assertions.assertEquals(userEntity.getPassword(), actualUser.getPassword());
        Assertions.assertEquals(userEntity.getName(), actualUser.getName());
        verify(userRepository).save(userEntity);
    }
*/
  /*  @Test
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
    }*/
}
