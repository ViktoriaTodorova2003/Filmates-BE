package nl.fontys.s3.controller;

import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.Converters.UserConverterController;
import nl.fontys.s3.controller.RequestsAndResponses.User.UpdateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserRequest;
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
    private UserConverterController userConverterController;

    @Autowired
    public UserController (UserService userService, UserConverterController userConverterController)
    {
        this.userService = userService;
        this.userConverterController = userConverterController;
    }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @GetMapping
    public ResponseEntity<GetAllUsersResponse> getAllUsers() {
        List<UserResponse> response = userConverterController.mapListUsertoResponse(userService.getAllUsers());
        return ResponseEntity.ok(GetAllUsersResponse.builder().allUserResponses(response).build());
    }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @GetMapping("{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable(value = "id") final Long id)
    {
        Optional<User> userOptional = userService.getUserById(id);
        Optional<UserResponse> userResponseOptional = userOptional.map(userConverterController::mapUserToResponse);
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



    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest request) {
        User newUser = userService.saveClient(userConverterController.mapRequestToUser(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(userConverterController.mapUserToResponse(newUser));
    }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @CrossOrigin(origins = "http://localhost:5173", methods = {RequestMethod.DELETE, RequestMethod.OPTIONS})
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @RolesAllowed({"CLIENT", "ADMIN"})
    @CrossOrigin(origins = "http://localhost:5173", methods = {RequestMethod.POST, RequestMethod.OPTIONS})
    @PutMapping("{id}")
    public ResponseEntity<UserResponse> updateUser(@RequestBody @Valid UpdateUserRequest request, @PathVariable Long id)
    {
        try {
            User updatedUser = userService.editUser(id, userConverterController.mapRequestToUser(request, id));
            return ResponseEntity.status(HttpStatus.CREATED).body(userConverterController.mapUserToResponse(updatedUser));
        } catch(Exception e){
            System.out.println(e.toString());
            return (ResponseEntity<UserResponse>) ResponseEntity.status(HttpStatus.FORBIDDEN);
        }

    }

}
