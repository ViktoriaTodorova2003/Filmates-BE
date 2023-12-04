package nl.fontys.s3.configuration.security.token.Impl;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import nl.fontys.s3.configuration.security.token.AccessToken;
import nl.fontys.s3.persistence.entity.RoleEnum;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

@EqualsAndHashCode
@Getter
public class AccessTokenImpl implements AccessToken {

    private final String username;
    private final Long userId;
    private final Set<RoleEnum> roles;

    public AccessTokenImpl(String username, Long userId, Collection<RoleEnum> roles) {
        this.username = username;
        this.userId = userId;
        this.roles = roles != null ? Set.copyOf(roles) : Collections.emptySet();
    }

    @Override
    public boolean hasRole(RoleEnum roleName) {
        return this.roles.contains(roleName);
    }

}
