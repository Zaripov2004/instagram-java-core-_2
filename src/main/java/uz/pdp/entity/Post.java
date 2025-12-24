package uz.pdp.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class Post {

    private UUID id;
    private UUID userId;
    private String content;
    private LocalDateTime createdAt;

    // Create post uchun constructor
    public Post(UUID userId, String content) {
        this.id = UUID.randomUUID();
        this.userId = userId;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Update post uchun
    public void setContent(String content) {
        this.content = content;
    }
}
