package dreamdev.moniepoint.data.repositories;

import dreamdev.moniepoint.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;


public interface UserRepository extends MongoRepository<User, String> {

//    long count();
//
//    User save(User user);
//
    Optional<User> findByEmail(String email);
//
//    void deleteAll();
}
