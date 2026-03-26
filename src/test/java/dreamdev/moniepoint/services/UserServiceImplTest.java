package dreamdev.moniepoint.services;

import dreamdev.moniepoint.data.repositories.UserRepository;
import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.exceptions.DuplicateUserException;
import dreamdev.moniepoint.exceptions.InvalidLoginDetailsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceImplTest {
    @Autowired
    private UserService userService;
    private UserRegistrationRequest registrationRequest;
    @Autowired
    private UserRepository userRepository;
    @BeforeEach
    public void setUp(){
        userRepository.deleteAll();
        registrationRequest = new UserRegistrationRequest();
        registrationRequest.setEmail("email");
        registrationRequest.setFirstName("John");
        registrationRequest.setLastName("Doe");
        registrationRequest.setPassword("password");

    }

    @Test
    public void register_successTest(){
        assertEquals(0L, userRepository.count());
        userService.register(registrationRequest);
        assertEquals(1L, userRepository.count());
    }
  @Test
    public void registerTwiceWithSameEmail_throwExceptionTest(){
        assertEquals(0L, userRepository.count());
        userService.register(registrationRequest);
        assertThrows(DuplicateUserException.class, ()-> userService.register(registrationRequest));
        assertEquals(1L, userRepository.count());
    }

    @Test
    public void loginRegisterUser_userIsLoggedInTest(){
        userService.register(registrationRequest);
        userService.login("email", "password");
        assertTrue(userRepository.findByEmail("email").get().isLoggedIn());
    }

    @Test
    public void loginUnregisteredUser_throwExceptionTest(){
       assertThrows(InvalidLoginDetailsException.class, ()-> userService.login("email", "password"));
    }

    @Test
    public void loginWithWrongPassword_throwExceptionTest(){
        userService.register(registrationRequest);
       assertThrows(InvalidLoginDetailsException.class, ()-> userService.login("email", "wrong_password"));
        assertFalse(userRepository.findByEmail("email").get().isLoggedIn());
    }

    @Test
    public void loginRegisteredUser_logoutUser_userIsLoggedOutTest(){
        userService.register(registrationRequest);
        userService.login("email", "password");
        assertTrue(userRepository.findByEmail("email").get().isLoggedIn());
        userService.logout("email");
        assertFalse(userRepository.findByEmail("email").get().isLoggedIn());
    }

    @Test
    public void logoutUnregisteredUser_ThrowsExceptionTest(){
        assertThrows(InvalidLoginDetailsException.class, ()-> userService.logout("email"));
    }

}