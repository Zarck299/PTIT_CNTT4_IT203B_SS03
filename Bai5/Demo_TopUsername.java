package Bai5;

import java.util.*;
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
        return username;
    }
}
public class Demo_TopUsername {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("alexander", "a@gmail.com", "ACTIVE"),
                new User("bob", "b@gmail.com", "ACTIVE"),
                new User("charlotte", "c@gmail.com", "ACTIVE"),
                new User("Benjamin", "d@gmail.com", "ACTIVE"),
                new User("david", "e@gmail.com", "ACTIVE")
        );
        users.stream()
                .sorted((u1, u2) -> u2.username.length() - u1.username.length())
                .limit(3)
                .forEach(user -> System.out.println(user.username));
    }
}