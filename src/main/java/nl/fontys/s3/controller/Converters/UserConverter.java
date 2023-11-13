package nl.fontys.s3.controller.Converters;

import nl.fontys.s3.controller.RequestsAndResponses.User.CreateUserRequest;
import nl.fontys.s3.controller.RequestsAndResponses.User.UserResponse;
import nl.fontys.s3.domain.User;

public class UserConverter {

    public static UserResponse mapUserToResponse(User user)
    {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .name(user.getName())
                .build();
    }

    public static User mapRequestToUser(CreateUserRequest request)
    {
        return User.builder()
                .id(request.getId())
                .username(request.getUsername())
                .name(request.getName())
                .password(request.getPassword())
                .build();
    }

}
