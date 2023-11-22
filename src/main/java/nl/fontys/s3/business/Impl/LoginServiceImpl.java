package nl.fontys.s3.business.Impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Interfaces.LoginService;
import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginResponse;
import nl.fontys.s3.persistence.Interfaces.UserRepository;
import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    //private final AccessTokenEncoder accessTokenEncoder;

    //@Override
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        UserEntity user = userRepository.findByUsername(loginRequest.getUsername());
        if (user == null) {
            //throw new InvalidCredentialsException();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "INVALID_CREDENTIALS");
        }

        if (!matchesPassword(loginRequest.getPassword(), user.getPassword())) {
            //throw new InvalidCredentialsException();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "INVALID_CREDENTIALS");
        }

        //String accessToken = generateAccessToken(user);
        return LoginResponse.builder().accessToken("accessToken").build();
    }

    private boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }


}
