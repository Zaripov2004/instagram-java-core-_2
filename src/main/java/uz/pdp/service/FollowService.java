package uz.pdp.service;

import uz.pdp.entity.User;
import uz.pdp.repository.FollowRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.session.Session;

import java.util.Set;
import java.util.UUID;

public class FollowService {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;

    public FollowService(FollowRepository fr, UserRepository ur) {
        this.followRepository = fr;
        this.userRepository = ur;
    }

    // Foydalanuvchini follow qilish
    public void followUser(String username) {
        User target = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("❌ User topilmadi"));

        if (target.getId().equals(Session.getCurrentUser().getId())) {
            throw new RuntimeException("❌ O‘zingni follow qila olmaysan");
        }

        followRepository.follow(Session.getCurrentUser().getId(), target.getId());
        System.out.println("✅ " + target.getUsername() + " follow qilindi");
    }

    // Mening followerlarimni ko‘rsatish
    public void myFollowers() {
        Set<UUID> ids = followRepository.getFollowers(Session.getCurrentUser().getId());

        if (ids.isEmpty()) {
            System.out.println("📭 Followerlar yo‘q");
            return;
        }

        System.out.println("👥 Mening followerlarim:");
        for (UUID id : ids) {
            userRepository.findById(id)
                    .ifPresent(u -> System.out.println("- " + u.getUsername()));
        }
    }
}
