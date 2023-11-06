package nl.fontys.s3.domain;

import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@Builder
public class User {
    private Long id;
    private String username;
    private String password;
    private String name;
}
