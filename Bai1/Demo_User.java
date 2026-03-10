package Bai1;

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
public class Demo_User {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@gmail.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );
        users.forEach(user ->
                System.out.println(user.username + " - " + user.email + " - " + user.status)
        );
    }
}