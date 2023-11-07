package nl.fontys.s3.controller;

import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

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

    @GetMapping("{id}")
    public UserDTO getUser(@PathVariable(value = "id") final Long id)
    {
        return userService.getUser(id);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable(value = "id") final Long id)
    {
        userService.deleteUser(id);
    }

    @PostMapping()
    public void createUser(@RequestBody @Valid CreateUserRequest request) {
        userService.createUser(request);
    }

    @GetMapping()
    public List<UserDTO> getAllUsers() {
        return userService.getAll();
    }

    @PutMapping("{id}")
    public void UpdateUser(@PathVariable(value = "id") final Long id,
                           @RequestBody @Valid CreateUserRequest request)
    {
        userService.editUser(id, request);
    }

}
