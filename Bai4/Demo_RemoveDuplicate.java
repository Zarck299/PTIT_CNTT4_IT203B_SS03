package Bai4;
import java.util.*;
import java.util.stream.Collectors;
class User {
    String username;
    String email;
    String status;
    public User(String username, String email, String status) {
        this.username = username;
        this.email = email;
        this.status = status;
    }
    @Override
    public String toString() {
        return username + " - " + email + " - " + status;
    }
}
public class Demo_RemoveDuplicate {
    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@gmail.com", "INACTIVE"),
                new User("alice", "alice@yahoo.com", "ACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );
        List<User> uniqueUsers = users.stream()
                .collect(Collectors.toMap(
                        user -> user.username,
                        user -> user,
                        (u1, u2) -> u1
                ))
                .values()
                .stream()
                .collect(Collectors.toList());
        uniqueUsers.forEach(System.out::println);
    }
}