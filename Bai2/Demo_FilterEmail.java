package Bai2;

import java.util.Arrays;
import java.util.List;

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
public class Demo_FilterEmail {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );
        users.stream()
                .filter(user -> user.email.endsWith("@gmail.com"))
                .map(user -> user.username)
                .forEach(System.out::println);
    }
}