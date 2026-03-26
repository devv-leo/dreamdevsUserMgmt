package dreamdev.moniepoint.services;

import dreamdev.moniepoint.data.repositories.UserRepository;
import dreamdev.moniepoint.data.repositories.UserRepositoryDeleted;
import dreamdev.moniepoint.dtos.requests.UserRegisterationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceImplTest {
    UserService userService;
    UserRepository userRepository;
    @BeforeEach
    public void setUp(){
        userService = new UserServiceImpl();
//        userRepository = new UserRepositoryDeleted();
        userRepository.deleteAll();
    }

//    @Test
//    public void register_successTest(){
//        assertEquals(0L, userRepository.count());
//        String result = userService.register("John", "Doe", "", "password");
//        assertEquals(1L, userRepository.count());
//    }
  @Test
    public void registerTwice_successTest(){
        assertEquals(0L, userRepository.count());
      UserRegisterationRequest   registerationRequest = new UserRegisterationRequest();
      registerationRequest.setEmail("email");
      registerationRequest.setFirstName("John");
      registerationRequest.setLastName("Doe");
      registerationRequest.setPassword("password");
        String result = userService.register(registerationRequest);
        userService.register(registerationRequest);
        assertEquals(2L, userRepository.count());
    }

    @Test
    public void loginRegisterUser_userIsLoggedInTest(){
        UserRegisterationRequest   registerationRequest = new UserRegisterationRequest();
        registerationRequest.setEmail("email");
        registerationRequest.setFirstName("John");
        registerationRequest.setLastName("Doe");
        registerationRequest.setPassword("password");
        String result = userService.register(registerationRequest);
        userService.login("email", "password");
        assertTrue(userRepository.findByEmail("email").get().isLoggedIn());
    }
    @Test
    public void loginRegisteredUser_logoutUser_userIsLoggedOutTest(){
        UserRegisterationRequest   registerationRequest = new UserRegisterationRequest();
        registerationRequest.setEmail("email");
        registerationRequest.setFirstName("John");
        registerationRequest.setLastName("Doe");
        registerationRequest.setPassword("password");

        String result = userService.register(registerationRequest);
        userService.login("email", "password");
        assertTrue(userRepository.findByEmail("email").get().isLoggedIn());
        userService.logout("email");
        assertFalse(userRepository.findByEmail("email").get().isLoggedIn());
    }

}