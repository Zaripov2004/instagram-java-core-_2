package uz.pdp.repository;

import uz.pdp.entity.Post;

import java.util.*;

public class PostRepository {
    private final Map<UUID, Post> posts = new HashMap<>();

    public void save(Post post) {
        posts.put(post.getId(), post);
    }

    public List<Post> findByUserId(UUID userId) {
        List<Post> result = new ArrayList<>();
        for (Post p : posts.values()) {
            if (p.getUserId().equals(userId)) {
                result.add(p);
            }
        }
        return result;
    }

    public Post findById(UUID id) {
        return posts.get(id);
    }

    public void delete(UUID id) {
        posts.remove(id);
    }
}
