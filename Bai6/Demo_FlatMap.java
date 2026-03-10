package Bai6;

import java.util.*;

class Post {
    List<String> tags;
    public Post(List<String> tags) {
        this.tags = tags;
    }
}
public class Demo_FlatMap {
    public static void main(String[] args) {
        List<Post> posts = Arrays.asList(
                new Post(Arrays.asList("java", "backend")),
                new Post(Arrays.asList("python", "data"))
        );
        posts.stream()
                .flatMap(post -> post.tags.stream())
                .forEach(System.out::println);
    }
}