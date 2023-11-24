package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Converters.UserConverter;
import nl.fontys.s3.business.Interfaces.LoginService;
import nl.fontys.s3.configuration.security.token.AccessTokenEncoder;
import nl.fontys.s3.configuration.security.token.Impl.AccessTokenImpl;
import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginResponse;
import nl.fontys.s3.domain.User;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenEncoder accessTokenEncoder;
    private UserConverter userConverter;

    //@Override
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        UserEntity userEntity = userRepository.findByUsername(loginRequest.getUsername());
        User user = userConverter.convert(userEntity);
        if (user == null) {
            //throw new InvalidCredentialsException();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "INVALID_CREDENTIALS");
        }

        if (!matchesPassword(loginRequest.getPassword(), user.getPassword())) {
            //throw new InvalidCredentialsException();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "INVALID_CREDENTIALS");
        }

        String accessToken = generateAccessToken(user);
        return LoginResponse.builder().accessToken(accessToken).build();
    }

    private boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    private String generateAccessToken(User user) {
        Long userId = user.getId() != null ? user.getId() : null;
        /*List<String> roles = user.getUserRoles().stream()
                .map(userRole -> userRole.getRole().toString())
                .toList();*/
        //TODO fix
        List<String> roles = new ArrayList<>();
        roles.add("ADMIN");
        return accessTokenEncoder.encode(
                new AccessTokenImpl(user.getUsername(), userId, roles));
    }


}
