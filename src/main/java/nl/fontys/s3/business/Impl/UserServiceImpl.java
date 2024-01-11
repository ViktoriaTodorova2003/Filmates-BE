package nl.fontys.s3.business.Impl;

//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.UserConverter;
import nl.fontys.s3.business.Interfaces.RoleService;
import nl.fontys.s3.business.Interfaces.UserService;

import nl.fontys.s3.configuration.security.token.AccessToken;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.RoleRepository;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.RoleEntity;
import nl.fontys.s3.persistence.entity.RoleEnum;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserConverter userConverter;
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private AccessToken requestAccessToken;

    @Override
    public List<User> getAllUsers() {
        List<User> allUsers = new ArrayList<>();
        for (UserEntity entity : userRepository.findAll()) {
            allUsers.add(userConverter.convert(entity));
        }
        return allUsers;
    }

    @Override
    public Optional<User> getUserById(Long id) {
        Optional<UserEntity> entity = userRepository.findById(id);
        return entity.map(userConverter::convert);
    }

    private User saveUser(User user, RoleEnum role) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        UserEntity userEntity = userConverter.convert(user);

        userEntity.setUserRoles(Set.of(
                RoleEntity.builder()
                        .user(userEntity)
                        .role(role)
                        .build()));
        return userConverter.convert(userRepository.save(userEntity));
    }

    @Override
    public User saveAdmin(User user) {
        return saveUser(user, RoleEnum.ADMIN);
    }


    @Override
    public User saveClient(User user) {
        return saveUser(user, RoleEnum.CLIENT);
    }


    @Override
    @Transactional
    public void deleteUser(Long id) {
        roleRepository.deleteByUserId(id);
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


    @Override
    public User editUser(Long id, User user) throws Exception {

            if (!requestAccessToken.hasRole(RoleEnum.ADMIN)) {
                if (!Objects.equals(requestAccessToken.getUserId(), id)) {
                    throw new Exception("STUDENT_ID_NOT_FROM_LOGGED_IN_USER");
                }
            }
            Optional<UserEntity> userEntityOptional = userRepository.findById(id);
            if (userEntityOptional.isPresent()) {
                User editUser = userConverter.convert(userEntityOptional.get());
                editUser.setName(user.getName());
                UserEntity updatedUser = userConverter.convert(editUser);
                updatedUser.setUserRoles(userEntityOptional.get().getUserRoles());
                userRepository.save(updatedUser);
                return editUser;
            }
            return null;

        }
    }
