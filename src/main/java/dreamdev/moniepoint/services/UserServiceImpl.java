package dreamdev.moniepoint.services;

import dreamdev.moniepoint.data.models.User;
import dreamdev.moniepoint.data.repositories.UserRepository;
import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.dtos.responses.LoginResponse;
import dreamdev.moniepoint.dtos.responses.LogoutResponse;
import dreamdev.moniepoint.dtos.responses.UserRegistrationResponse;
import dreamdev.moniepoint.exceptions.DuplicateUserException;
import dreamdev.moniepoint.exceptions.InvalidLoginDetailsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Optional;

import static dreamdev.moniepoint.utils.Mapper.*;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserRegistrationResponse register(UserRegistrationRequest userRegistrationRequest) {
        if(userRepository.findByEmail(userRegistrationRequest.getEmail()).isPresent()) throw new DuplicateUserException("User with email " + userRegistrationRequest.getEmail() + " already exists");
        User savedUser =  userRepository.save(map(userRegistrationRequest));
        return map(savedUser);
    }

    @Override
    public LoginResponse login(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isEmpty()) throw new InvalidLoginDetailsException("User with email " + email + " does not exist");

        User user = optionalUser.get();
        if(!user.getPassword().equals(password)) throw new InvalidLoginDetailsException("Invalid password");
        user.setLoggedIn(true);
        User savedUser = userRepository.save(user);
        return mapToLoginResponse(savedUser);
    }

    @Override
    public LogoutResponse logout(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isEmpty()) throw new InvalidLoginDetailsException("User with email " + email + " does not exist");
        User user = optionalUser.get();
        user.setLoggedIn(false);
        User savedUser = userRepository.save(user);
        return mapToLogoutResponse(savedUser);

    }

}
