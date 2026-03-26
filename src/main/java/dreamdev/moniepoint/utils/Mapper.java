package dreamdev.moniepoint.utils;

import dreamdev.moniepoint.data.models.User;
import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.dtos.responses.LoginResponse;
import dreamdev.moniepoint.dtos.responses.LogoutResponse;
import dreamdev.moniepoint.dtos.responses.UserRegistrationResponse;

import java.time.format.DateTimeFormatter;

public class Mapper {
    public static User map(UserRegistrationRequest userRegistrationRequest) {
        User user = new User();
        user.setFirstName(userRegistrationRequest.getFirstName());
        user.setLastName(userRegistrationRequest.getLastName());
        user.setEmail(userRegistrationRequest.getEmail());
        user.setPassword(userRegistrationRequest.getPassword());
        user.setRole("USER");
        return user;
    }


    public static UserRegistrationResponse map(User savedUser) {
        UserRegistrationResponse userRegistrationResponse = new UserRegistrationResponse();
        userRegistrationResponse.setEmail(savedUser.getEmail());
        userRegistrationResponse.setLoggedIn(savedUser.isLoggedIn());
        return userRegistrationResponse;
    }



    public static LogoutResponse mapToLogoutResponse(User savedUser) {
        LogoutResponse logoutResponse = new LogoutResponse();
        logoutResponse.setLoggedIn(savedUser.isLoggedIn());
        logoutResponse.setEmail(savedUser.getEmail());
        return logoutResponse;
    }

    public static LoginResponse mapToLoginResponse(User savedUser) {
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setLoggedIn(savedUser.isLoggedIn());
        loginResponse.setEmail(savedUser.getEmail());
        return loginResponse;
    }
}
