package dreamdev.moniepoint.data.repositories;

import dreamdev.moniepoint.data.models.User;
import dreamdev.moniepoint.data.repositories.UserRepository;
import dreamdev.moniepoint.data.repositories.UserRepositoryDeleted;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest {
    UserRepositoryDeleted userRepository;

    @BeforeEach
    public void setUp(){
        userRepository = new UserRepositoryDeleted();
    }

    @Test
    public void newRepository_countIsZeroTest(){
        assertEquals(0L, userRepository.count());
    }

    @Test
    public void saveUser_countIsOneTest(){
        assertEquals(0L, userRepository.count());
        User user = new User();
        user.setEmail("email@gmail.com");
        User savedUser = userRepository.save(user);
        assertEquals(1L, userRepository.count());
    }

    @Test
    public void saveUser_findUserByEmailReturnsSavedUserTest(){
        User user = new User();
        user.setEmail("userEmail@email.com");
        User savedUser = userRepository.save(user);

        Optional<User> optionalUser = userRepository.findByEmail("useremail@email.com");
        User foundUser = optionalUser.get();
        assertEquals("userEmail@email.com",foundUser.getEmail());

    }



}