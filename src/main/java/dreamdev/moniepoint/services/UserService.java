package dreamdev.moniepoint.services;

import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.dtos.responses.LoginResponse;
import dreamdev.moniepoint.dtos.responses.LogoutResponse;
import dreamdev.moniepoint.dtos.responses.UserRegistrationResponse;

public interface UserService {
    UserRegistrationResponse register(UserRegistrationRequest userRegistrationRequest);

    LoginResponse login(String email, String password);

    LogoutResponse logout(String email);
}
