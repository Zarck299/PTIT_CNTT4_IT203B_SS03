package Bai3;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class User {
    String username;
    String email;
    String status;
    public User(String username, String email, String status) {
        this.username = username;
        this.email = email;
        this.status = status;
    }
}
class UserRepository {
    List<User> users = Arrays.asList(
            new User("alice", "alice@gmail.com", "ACTIVE"),
            new User("bob", "bob@yahoo.com", "INACTIVE"),
            new User("charlie", "charlie@gmail.com", "ACTIVE")
    );
    public Optional<User> findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.username.equals(username))
                .findFirst();
    }
}
public class Demo_Optional {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        Optional<User> user = repo.findUserByUsername("alice");
        if (user.isPresent()) {
            System.out.println("Welcome " + user.get().username);
        } else {
            System.out.println("Guest login");
        }
    }
}