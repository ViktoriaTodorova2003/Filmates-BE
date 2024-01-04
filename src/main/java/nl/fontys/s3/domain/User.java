package nl.fontys.s3.domain;

import lombok.*;
import nl.fontys.s3.persistence.entity.RoleEnum;

import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Long id;
    private String username;
    private String password;
    private String name;
    private Set<RoleEnum> roles;
    //TODO
    //127.17.0.3
    //mysql_filmates
}
