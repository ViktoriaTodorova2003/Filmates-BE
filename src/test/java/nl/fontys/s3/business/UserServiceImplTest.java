package nl.fontys.s3.business;


import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.business.Converters.UserConverter;
import nl.fontys.s3.configuration.security.token.AccessToken;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.RoleRepository;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.RoleEnum;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;


public class UserServiceImplTest {
    UserRepository userRepository = mock(UserRepository.class);
    UserConverter userConverter = mock(UserConverter.class);
    RoleRepository roleRepository = mock(RoleRepository.class);
    PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    AccessToken accessToken = mock(AccessToken.class);
    UserServiceImpl userServiceImpl = new UserServiceImpl(userConverter, userRepository, roleRepository, passwordEncoder, accessToken);
    private final Long validId = 1L;
    private final Long invalidId = 99L;
    private final String validName = "Ana";
    private final String validUsername = "ana";
    private final String validPassword = "12345";

    private List<User> allUsers = new ArrayList<>();
    private List<UserEntity> allUserEntities = new ArrayList<>();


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

    private final UserEntity updatedEntity = UserEntity.builder()
            .id(userEntity.getId())
            .username(userEntity.getUsername())
            .password(userEntity.getPassword())
            .name("Ana Smith")
            .build();
    private final User updatedUser = User.builder()
            .id(userEntity.getId())
            .username(userEntity.getUsername())
            .password(userEntity.getPassword())
            .name("Ana Smith")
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
    public void create_CreateClientSuccessfully() {
        //arrange
        when(userRepository.save(userEntity)).thenReturn(userEntity);
        when(userConverter.convert(exampleUser)).thenReturn(userEntity);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);

        //act
        User actualUser = userServiceImpl.saveClient(exampleUser);

        //assert
        Assertions.assertEquals(validId, actualUser.getId());
        Assertions.assertEquals(exampleUser.getId(), actualUser.getId());
        Assertions.assertEquals(exampleUser.getUsername(), actualUser.getUsername());
        Assertions.assertEquals(exampleUser.getPassword(), actualUser.getPassword());
        Assertions.assertEquals(exampleUser.getName(), actualUser.getName());
        verify(userRepository).save(userEntity);
    }

    @Test
    public void create_CreateAdminSuccessfully() {
        //arrange
        when(userRepository.save(userEntity)).thenReturn(userEntity);
        when(userConverter.convert(exampleUser)).thenReturn(userEntity);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);

        //act
        User actualUser = userServiceImpl.saveAdmin(exampleUser);

        //assert
        Assertions.assertEquals(validId, actualUser.getId());
        Assertions.assertEquals(exampleUser.getId(), actualUser.getId());
        Assertions.assertEquals(exampleUser.getUsername(), actualUser.getUsername());
        Assertions.assertEquals(exampleUser.getPassword(), actualUser.getPassword());
        Assertions.assertEquals(exampleUser.getName(), actualUser.getName());
        verify(userRepository).save(userEntity);
    }

    @Test
    public void delete_DeleteUserSuccessfully()
    {
        //arrange
        Long userIdToDelete = 1L;

        //act
        userServiceImpl.deleteUser(userIdToDelete);

        //assert
        verify(userRepository).deleteById(userIdToDelete);
    }

    @Test
    public void getAllUsers_ReturnsListOfUsers() {
        //arrange
        allUsers.add(exampleUser);
        allUserEntities.add(userEntity);
        when(userRepository.findAll()).thenReturn(allUserEntities);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);
        
        //act
        List<User> actualUsers = userServiceImpl.getAllUsers();
        
        //assert
        Assertions.assertEquals(allUsers.size(), actualUsers.size());
        Assertions.assertEquals(allUsers.get(0), actualUsers.get(0));
        verify(userRepository).findAll();
    }

    //wth help
    @Test
    public void editUser() throws Exception {
        //arrange
        when(accessToken.hasRole(RoleEnum.ADMIN)).thenReturn(true);
        when(accessToken.getUserId()).thenReturn(validId);

        when(userRepository.save(updatedEntity)).thenReturn(updatedEntity);
        when(userRepository.findById(validId)).thenReturn(Optional.of(userEntity));
        when(userConverter.convert(exampleUser)).thenReturn(userEntity);
        when(userConverter.convert(updatedUser)).thenReturn(updatedEntity);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);
        when(userConverter.convert(updatedEntity)).thenReturn(updatedUser);

        //act
        User editResult = userServiceImpl.editUser(validId, updatedUser);

        //assert
        Assertions.assertEquals(updatedUser.getId(), editResult.getId());
        Assertions.assertEquals(updatedUser.getName(), editResult.getName());

        verify(userRepository).findById(validId);
        //verify(userRepository).save(updatedEntity);
    }

    @Test
    public void editUser_invalidUserId_throwsException() throws Exception {
        // arrange
        when(accessToken.hasRole(RoleEnum.ADMIN)).thenReturn(false);
        when(accessToken.getUserId()).thenReturn(invalidId);

        // act
        Throwable exception = Assertions.assertThrows(Exception.class, () -> {
            userServiceImpl.editUser(validId, updatedUser);
        });

        //assert
        Assertions.assertNotNull(exception);
    }


    /*@Test
    public void editUser_successfulEdit() throws Exception {
        // arrange
        when(accessToken.hasRole(RoleEnum.ADMIN.name())).thenReturn(false);
        when(accessToken.getUserId()).thenReturn(validId);
        //when(userRepository.findById(validId)).thenReturn(Optional.of(userEntity));
        when(userRepository.findById(eq(validId))).thenReturn(Optional.of(userEntity));
        when(userConverter.convert(exampleUser)).thenReturn(userEntity);
        when(userConverter.convert(updatedUser)).thenReturn(updatedEntity);
        when(userConverter.convert(userEntity)).thenReturn(exampleUser);
        when(userConverter.convert(updatedEntity)).thenReturn(updatedUser);
        when(userRepository.save(updatedEntity)).thenReturn(updatedEntity);

        // act
        User editResult = userServiceImpl.editUser(validId, updatedUser);

        // assert
        Assertions.assertEquals(updatedUser.getId(), editResult.getId());
        Assertions.assertEquals(updatedUser.getName(), editResult.getName());

        verify(userRepository).findById(validId);
        //verify(userRepository).save(updatedEntity);
        verify(userRepository).save(eq(updatedEntity));
    }*/

}
