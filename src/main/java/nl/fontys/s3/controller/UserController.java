package nl.fontys.s3.controller;

import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import nl.fontys.s3.controller.AllConverters;

import java.util.List;
import java.util.stream.Collectors;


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
        UserEntity userEntity = userService.getUser(id);
        UserDTO userDTO = AllConverters.mapUserEntityToUserDTO(userEntity);
        return userDTO;
        //return userService.getUser(id);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable(value = "id") final Long id)
    {
        userService.deleteUser(id);
    }

    @PostMapping()
    public UserDTO createUser(@RequestBody @Valid CreateUserRequest request) {
        UserEntity userEntity = userService.createUser(request);
        return AllConverters.mapUserEntityToUserDTO(userEntity);
    }

    @GetMapping()
    public List<UserDTO> getAllUsers() {
        List<UserEntity> allUsers = userService.getAll();
        return allUsers.stream().map(AllConverters:: mapUserEntityToUserDTO).collect(Collectors.toList());
    }

    @PutMapping("{id}")
    public void UpdateUser(@PathVariable(value = "id") final Long id,
                           @RequestBody @Valid CreateUserRequest request)
    {
        userService.editUser(id, request);
    }

}
