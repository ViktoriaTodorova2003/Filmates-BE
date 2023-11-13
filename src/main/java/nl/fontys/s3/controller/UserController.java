package nl.fontys.s3.controller;

import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.Converters.UserConverter;
import nl.fontys.s3.controller.RequestsAndResponses.CreateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.GetAllUsersResponse;
import nl.fontys.s3.controller.RequestsAndResponses.UserResponse;
import nl.fontys.s3.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController (UserService userService)
    {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<GetAllUsersResponse> getAllUsers() {
        List<User> response = userService.getAllUsers();
        return ResponseEntity.ok(GetAllUsersResponse.builder().users(response).build());
    }

    @GetMapping("{id}")
    public UserResponse getUser(@PathVariable(value = "id") final Long id)
    {
        return UserConverter.mapUserToResponse(userService.getUserById(id));
        //return userService.getUser(id);
    }

    @PostMapping()
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid CreateUserRequest request) {
        User newUser = userService.saveUser(UserConverter.mapRequestToUser(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserConverter.mapUserToResponse(newUser));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<UserResponse> updateUser(@RequestBody @Valid CreateUserRequest request, Long id)
    {
        User updatedUser = userService.editUser(UserConverter.mapRequestToUser(request), id);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserConverter.mapUserToResponse(updatedUser));
    }

   /*

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable(value = "id") final Long id)
    {
        userService.deleteUser(id);
    }

    @PostMapping()
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody @Valid CreateUserRequest request) {
        User newUser = userService.createUser(AllConverters.convertToUser(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(AllConverters.convertToResponse(newUser));
    }

    @GetMapping()
    public List<UserDTO> getAllUsers() {
        List<UserEntity> allUsers = userService.getAllUsers();
        return allUsers.stream().map(AllConverters:: mapUserEntityToUserDTO).collect(Collectors.toList());
    }

    @PutMapping("{id}")
    public void UpdateUser(@PathVariable(value = "id") final Long id,
                           @RequestBody @Valid CreateUserRequest request)
    {
        userService.editUser(id, request);
    }*/

}
