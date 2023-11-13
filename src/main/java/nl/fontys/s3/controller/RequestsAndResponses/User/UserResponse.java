package nl.fontys.s3.controller.RequestsAndResponses.User;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private long id;
    private String username;
    private String password;
    private String name;
}
