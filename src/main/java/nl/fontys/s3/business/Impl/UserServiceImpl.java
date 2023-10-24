package nl.fontys.s3.business.Impl;

import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.DTO.UserDTOMapper;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private UserRepo userRepo;
    private final UserDTOMapper userDTOMapper;

    @Autowired
    public UserServiceImpl(UserRepo userRepo, @Autowired(required = false) UserDTOMapper userDTOMapper)
    {
        this.userRepo = userRepo;
        this.userDTOMapper = userDTOMapper;
    }

    @Override
    public UserDTO getUser(Integer id)
    {
        User user = userRepo.getUserById(id);
        if (user != null) {
            return userDTOMapper.apply(user);
        } else {
            return null;
        }
        /*return userRepo.getUserById(id)
                .map(userDTOMapper));*/
    }

    /*public void createUser (Integer id, String username, String name, String password){
        userRepo.addUser(id, username, name, password);
    }*/

    @Override
    public User createUser(CreateUserRequest request) {
        // Convert CreateUserRequest to User
        User newUser = User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();

        userRepo.addUser(newUser);
        return newUser;
    }


    @Override
    public boolean deleteUser(Integer id){
        return  userRepo.deleteUserById(id);
    }

    /*public void editUser(Integer id, String newUsername, String newName, String newPassword){
        userRepo.editUser(id, newUsername, newName, newPassword);
    }*/

    @Override
    public User editUser(UpdateUserRequest request)
    {
        User user = userRepo.getUserById(request.getId());
        if (user == null)
        {
            //bad
        }

        User otherUser = editFields(request, user);
        return otherUser;
    }

    @Override
    public User editFields(UpdateUserRequest request, User user)
    {
        user.setId(request.getId());
        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        userRepo.addUser(user);
        return user;
    }

    @Override
    public UserRepo getUserRepo(){
        return this.userRepo;
    }
}
