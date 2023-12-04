package nl.fontys.s3.configuration.security.token;

import nl.fontys.s3.persistence.entity.RoleEnum;

import java.util.Set;

public interface AccessToken {
    String getUsername();

    Long getUserId();

    Set<RoleEnum> getRoles();

    boolean hasRole(RoleEnum roleName);
}
