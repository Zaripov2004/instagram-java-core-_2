package uz.pdp.service;

import uz.pdp.entity.Post;
import uz.pdp.repository.PostRepository;
import uz.pdp.session.Session;

import java.util.List;
import java.util.UUID;

public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Post yaratish
    public void createPost(String content) {
        if (!Session.isAuthenticated())
            throw new RuntimeException("❌ Iltimos, login qiling!");

        Post post = new Post(Session.getCurrentUser().getId(), content);
        postRepository.save(post);
        System.out.println("✅ Post yaratildi: " + content);
    }

    // Mening postlarim
    public List<Post> myPosts() {
        if (!Session.isAuthenticated())
            throw new RuntimeException("❌ Iltimos, login qiling!");

        return postRepository.findByUserId(Session.getCurrentUser().getId());
    }

    // Postni yangilash
    public void updatePost(UUID postId, String newContent) {
        Post post = postRepository.findById(postId);
        if (post == null)
            throw new RuntimeException("❌ Post topilmadi");

        if (!post.getUserId().equals(Session.getCurrentUser().getId()))
            throw new RuntimeException("❌ Ruxsat yo‘q");

        post.setContent(newContent);
        System.out.println("✅ Post yangilandi: " + newContent);
    }

    // Postni o‘chirish
    public void deletePost(UUID postId) {
        Post post = postRepository.findById(postId);
        if (post == null)
            throw new RuntimeException("❌ Post topilmadi");

        if (!post.getUserId().equals(Session.getCurrentUser().getId()))
            throw new RuntimeException("❌ Ruxsat yo‘q");

        postRepository.delete(postId);
        System.out.println("✅ Post o‘chirildi");
    }
}
