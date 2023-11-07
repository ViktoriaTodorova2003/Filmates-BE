package nl.fontys.s3;


import nl.fontys.s3.business.Impl.UserServiceImpl;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.DTO.UserDTOMapper;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.Impl.UserRepoImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UserServiceImplTest {

    private UserRepoImpl userRepoMock;
    private UserDTOMapper userDTOMapper;
    private UserServiceImpl userService;

    @BeforeEach
    public void setup(){
        userRepoMock = mock(UserRepoImpl.class);
        userDTOMapper = new UserDTOMapper();
        userService = new UserServiceImpl(userRepoMock, userDTOMapper);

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

    /*UserService userService = new UserService(new UserRepo());*/
    
    @Test
    void userServiceInitialization() {
        UserServiceImpl userService = new UserServiceImpl(userRepoMock, userDTOMapper);
        assertNotNull(userService);
    }

    @Test
    void verifyUserRepoInjection() {
        UserServiceImpl userService = new UserServiceImpl(userRepoMock, userDTOMapper);
        UserRepo injectedRepo = userService.getUserRepo();
        assertEquals(userRepoMock, injectedRepo);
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
    }
}
