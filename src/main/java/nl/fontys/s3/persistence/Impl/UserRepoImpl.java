package nl.fontys.s3.persistence.Impl;

import lombok.Getter;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepo;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



@Repository
@Getter
public class UserRepoImpl implements UserRepo {

    private List<User> userList;

    public UserRepoImpl()
    {
        this.userList = new ArrayList<>();

        User user1 = User.builder().id(1L).username("ana").name("Ana").password("12345").build();
        User user2 = User.builder().id(2L).username("bobby").name("Bobby").password("23456").build();
        User user3 = User.builder().id(3L).username("casey").name("Casey").password("34567").build();
        User user4 = User.builder().id(4L).username("derek").name("Derek").password("45678").build();
        User user5 = User.builder().id(5L).username("elena").name("Elena").password("56789").build();

        userList.addAll(Arrays.asList(user1,user2,user3,user4,user5));
    }

    @Override
    public User getUserById(Integer id){
        for (User user: getUserList()) {
            if(id.equals(user.getId())) {
                return user;
            }
        }
        return null;
    }

    /*public void addUser(int id, String username, String name, String password) {
        User newUser = User.builder().id(id).username(username).name(name).password(password).build();
        userList.add(newUser);
    }*/

    @Override
    public User addUser(User newUser) {
        //User newUser = User.builder().id(id).username(username).name(name).password(password).build();
        userList.add(newUser);
        return newUser;
    }

    @Override
    public boolean deleteUserById(Long id){
        boolean isDeleted = false;
        for (User user: userList) {
            if(id.equals(user.getId())) {
                userList.remove(user);
                isDeleted = true;
                return isDeleted;
            }
        }
        return isDeleted;
    }

    @Override
    public void editUser(Long id, String newUsername, String newName, String newPassword){
        this.deleteUserById(id);
        User editedUser = User.builder().id(id).username(newUsername).name(newName).password(newPassword).build();
    }

}
