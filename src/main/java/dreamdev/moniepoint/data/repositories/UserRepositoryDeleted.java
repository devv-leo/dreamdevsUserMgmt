package dreamdev.moniepoint.data.repositories;

import dreamdev.moniepoint.data.models.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepositoryDeleted{
    private static Map<String, User> users = new HashMap<>();

    private static long count = 0L;
//    @Override
    public long count() {
        return count;
    }

//    @Override
    public User save(User user) {
        users.put(user.getEmail().toLowerCase(), user);
        count++;
        System.out.println("Count is now "+ count);
        return null;
    }

//    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.of(users.get(email.toLowerCase()));
    }

//    @Override
    public void deleteAll() {
        users = new HashMap<>();
        count = 0L;
    }
}
