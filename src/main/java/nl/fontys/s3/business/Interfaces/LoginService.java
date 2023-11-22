package nl.fontys.s3.business.Interfaces;

import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginRequest;
import nl.fontys.s3.controller.RequestsAndResponses.Login.LoginResponse;

public interface LoginService {
    //@Override
    LoginResponse login(LoginRequest loginRequest);

}
