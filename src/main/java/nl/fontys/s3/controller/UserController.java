package nl.fontys.s3.controller;

import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.Converters.UserConverter;
import nl.fontys.s3.controller.RequestsAndResponses.User.CreateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.User.GetAllUsersResponse;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserResponse;
import nl.fontys.s3.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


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
        List<UserResponse> response = UserConverter.mapListUsertoResponse(userService.getAllUsers());
        return ResponseEntity.ok(GetAllUsersResponse.builder().allUserResponses(response).build());
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable(value = "id") final Long id)
    {
        Optional<User> userOptional = userService.getUserById(id);
        Optional<UserResponse> userResponseOptional = userOptional.map(UserConverter::mapUserToResponse);
        return userResponseOptional
                .map(userResponse -> ResponseEntity.ok().body(userResponse))
                .orElseGet(() -> ResponseEntity.notFound().build());
        //return userService.getUser(id);
    }

    /*@GetMapping("{id}")
    public UserResponse getUser(@PathVariable(value = "id") final Long id)
    {
        return UserConverter.mapUserToResponse(userService.getUserById(id));
        //return userService.getUser(id);
    }*/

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

    /*@PutMapping
    public ResponseEntity<UserResponse> updateUser(@RequestBody @Valid CreateUserRequest request, Long id)
    {
        User updatedUser = userService.editUser(UserConverter.mapRequestToUser(request), id);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserConverter.mapUserToResponse(updatedUser));
    }*/

}
