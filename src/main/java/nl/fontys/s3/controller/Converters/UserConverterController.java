package nl.fontys.s3.controller.Converters;

import nl.fontys.s3.business.Interfaces.UserService;
import nl.fontys.s3.controller.RequestsAndResponses.User.UpdateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserResponse;
import nl.fontys.s3.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserConverterController {

    private UserService userService;

    @Autowired
    public UserConverterController (UserService userService)
    {
        this.userService = userService;
    }
    public UserResponse mapUserToResponse(User user)
    {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .name(user.getName())
                .build();
    }

    public User mapRequestToUser(UserRequest request)
    {
        return User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();
    }

    public User mapRequestToUser(UpdateUserRequest request, Long id)
    {
        Optional<User> userOptional = userService.getUserById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setName(request.getName());
            return user;
        }
        return null;
    }

    public List<UserResponse> mapListUsertoResponse(List<User> users)
    {
        List<UserResponse> responseList = new ArrayList<>();
        for( User user : users)
        {
           responseList.add(mapUserToResponse(user));
        }
        return responseList;
    }


}
