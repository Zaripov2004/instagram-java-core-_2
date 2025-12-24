package uz.pdp.repository;

import java.util.*;

public class FollowRepository {

    // Key = follow qilingan userId, Value = uning followerlari
    private final Map<UUID, Set<UUID>> followersMap = new HashMap<>();

    // Follower qo‘shish
    public void follow(UUID followerId, UUID followingId) {
        followersMap
                .computeIfAbsent(followingId, k -> new HashSet<>())
                .add(followerId);
    }

    // Followerlarni olish
    public Set<UUID> getFollowers(UUID userId) {
        // yangi HashSet qaytarish → originalni o‘zgartirishni oldini oladi
        return new HashSet<>(followersMap.getOrDefault(userId, Collections.emptySet()));
    }

    // Optional: unfollow qilish
    public void unfollow(UUID followerId, UUID followingId) {
        Set<UUID> set = followersMap.get(followingId);
        if (set != null) {
            set.remove(followerId);
            if (set.isEmpty()) followersMap.remove(followingId);
        }
    }
}
