package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.UserConverter;
import nl.fontys.s3.business.Interfaces.UserService;

import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    //@Autowired
    private UserConverter userConverter;
    private UserRepository userRepository;

    @Override
    public List<User> getAllUsers()
    {
        //return userRepository.findAll();
        List<User> allUsers = new ArrayList<>();
        for (UserEntity entity : userRepository.findAll())
        {
            allUsers.add(userConverter.convert(entity));
        }
        return allUsers;
    }

    /*@Override
    public User getUserById(Long id)
    {
        *//*Optional<UserEntity> userOptional = userRepository.findById(id);
        return userOptional.orElse(null);*//*
        return UserConverter.convert(userRepository.findById(id).orElse(null));
    }*/

    @Override
    public Optional<User> getUserById(Long id)
    {
        /*Optional<UserEntity> userOptional = userRepository.findById(id);
        return userOptional.orElse(null);*/
        //return UserConverter.convert(userRepository.findById(id).orElse(null));
        Optional<UserEntity> entity = userRepository.findById(id);
        return entity.map(userConverter::convert);
    }


    @Override
    public User saveUser(User user) {
        /*UserEntity savedUser = saveNewUser(user);
        return UserConverter.convert(savedUser);*/
        return userConverter.convert(userRepository.save(userConverter.convert(user)));
    }

    @Override
    public void deleteUser(Long id)
    {
        userRepository.deleteById(id);
    }

    /*@Override
    public User editUser(User user, Long id)
    {
        User updatedUser = this.getUserById(id);
        updatedUser.setName(user.getName());
        updatedUser.setUsername(user.getUsername());
        updatedUser.setPassword(user.getPassword());
        return this.saveUser(updatedUser);
    }*/


    /*@Override
    public void editUser(Long id, CreateUserRequest request){
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        if (userEntityOptional.isPresent()) {
            UserEntity existingUser = userEntityOptional.get();
            existingUser.setName(request.getName());
            existingUser.setUsername(request.getUsername());
            existingUser.setPassword(request.getPassword());
            userRepository.save(existingUser);
        }
    }*/
}
