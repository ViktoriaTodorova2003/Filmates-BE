package nl.fontys.s3.business.Impl;

import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.DTO.UserDTO;
import nl.fontys.s3.controller.DTO.UserDTOMapper;
import nl.fontys.s3.domain.CreateUserRequest;
import nl.fontys.s3.domain.UpdateUserRequest;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    private UserRepo userRepo;
    private final UserDTOMapper userDTOMapper;

    @Autowired
    public UserServiceImpl(UserRepo userRepo, @Autowired(required = false) UserDTOMapper userDTOMapper)
    {
        this.userRepo = userRepo;
        this.userDTOMapper = userDTOMapper;
    }

    public List<UserDTO> getAll()
    {
        List<UserDTO> allUsersDto = new ArrayList<>();
        for(UserEntity userEntity : userRepository.findAll())
        {
            UserDTO userDTO = mapUserEntityToUserDTO(userEntity);
            allUsersDto.add(userDTO);
        }
        return allUsersDto;
    }

    @Override
    public UserDTO getUser(Long id)
    {
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        if (userEntityOptional.isPresent()) {
            UserEntity userEntity = userEntityOptional.get();
            User user = mapUserEntityToUser(userEntity); // You'll need to implement this method
            return userDTOMapper.apply(user);
        } else {
            return null;
        }
    }

/*    @Override
    public UserDTO getUser(Integer id)
    {
        User user = userRepo.getUserById(id);
        if (user != null) {
            return userDTOMapper.apply(user);
        } else {
            return null;
        }
        *//*return userRepo.getUserById(id)
                .map(userDTOMapper));*//*
    }*/

    /*public void createUser (Integer id, String username, String name, String password){
        userRepo.addUser(id, username, name, password);
    }*/

    @Override
    public User createUser(CreateUserRequest request) {

        UserEntity userEntity = new UserEntity();
        userEntity.setName(request.getName());
        userEntity.setUsername(request.getUsername());
        userEntity.setPassword(request.getPassword());
        this.userRepository.save(userEntity);

// Convert CreateUserRequest to User
        User newUser = User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();

        userRepo.addUser(newUser);
        return newUser;

       /* // Convert CreateUserRequest to User
        User newUser = User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();

        userRepo.addUser(newUser);
        return newUser;*/
    }


    @Override
    public boolean deleteUser(Long id){
        return  userRepo.deleteUserById(id);
    }

    /*public void editUser(Integer id, String newUsername, String newName, String newPassword){
        userRepo.editUser(id, newUsername, newName, newPassword);
    }*/

/*    @Override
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
    public void editFields(UpdateUserRequest request, User user)
    {
        user.setId(request.getId());
        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        userRepo.addUser(user);
        return user;

    }*/

    @Override
    public UserRepo getUserRepo(){
        return this.userRepo;
    }

    public User mapUserEntityToUser(UserEntity userEntity) {
        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .build();
    }

    public UserDTO mapUserEntityToUserDTO(UserEntity userEntity) {
        return UserDTO.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .name(userEntity.getName())
                .build();
    }
}
