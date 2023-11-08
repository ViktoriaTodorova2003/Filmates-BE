package nl.fontys.s3;


//import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.business.Interfaces.UserService;
/*import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.DTO.UserDTOMapper;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.Impl.UserRepoImpl;*/
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.junit.jupiter.api.*;
//import org.junit.Test;
/*import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;*/
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/*import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;*/
import java.util.Optional;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class UserServiceImplTest {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void save_shouldSaveNewUserWithAllFields() {
        UserEntity expectedUser = UserEntity.builder()
                .id(1L)
                .name("Alexandra")
                .username("alexandra")
                .password("111aaa")
                .build();
        userRepository.save(expectedUser);
        Optional<UserEntity> user = userRepository.findById(1L);
        UserEntity foundUser = user.orElse(null);

        assertEquals(expectedUser, foundUser);
    }

    /*private UserRepoImpl userRepoMock;
    private UserDTOMapper userDTOMapper;
    private UserServiceImpl userService;

    @BeforeEach
    public void setup(){
        userRepoMock = mock(UserRepoImpl.class);
        userDTOMapper = new UserDTOMapper();
        userService = new UserServiceImpl(userDTOMapper);

        List<User> userList = new ArrayList<>();
        User user1 = User.builder().id(1L).username("ana").name("Ana").password("12345").build();
        User user2 = User.builder().id(2L).username("bobby").name("Bobby").password("23456").build();
        User user3 = User.builder().id(3L).username("casey").name("Casey").password("34567").build();
        User user4 = User.builder().id(4L).username("derek").name("Derek").password("45678").build();
        User user5 = User.builder().id(5L).username("elena").name("Elena").password("56789").build();
        userList.addAll(Arrays.asList(user1,user2,user3,user4,user5));

        when(userRepoMock.getUserById(1L)).thenReturn(user1);
        when(userRepoMock.getUserById(999L)).thenReturn(null);
    }

    *//*UserService userService = new UserService(new UserRepo());*//*
    
    @Test
    void userServiceInitialization() {
        //UserServiceImpl userService = new UserServiceImpl(userRepoMock, userDTOMapper);
        assertNotNull(userService);
    }

    @Test
    void verifyUserRepoInjection() {
        //UserServiceImpl userService = new UserServiceImpl(userRepoMock, userDTOMapper);
        //UserRepo injectedRepo = userService.getUserRepo();
        //assertEquals(userRepoMock, injectedRepo);
    }

    @Test
    void ReturnUser_ShouldReturnUserWithMatchingId() {
        Long expectedId = 1L;
        UserDTO actualUser = userService.getUser(expectedId);
        assertEquals(expectedId, actualUser.id());
    }

   @Test
    void ReturnUser_ShouldReturnNull_WhenIdNotFound() {
        Long id = 999L;
        UserDTO actualUser = userService.getUser(id);
        assertNull(actualUser);
    }*/
}
