package uz.pdp.repository;

import uz.pdp.entity.User;

import java.util.*;

public class UserRepository {
    private final Map<UUID, User> users = new HashMap<>();

    public void save(User user) {
        users.put(user.getId(), user);
    }

    public boolean existsByUsername(String username) {
        return users.values().stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
    }

    public boolean existsByEmail(String email) {
        return users.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public Optional<User> findByUsernameOrEmail(String login) {
        return users.values().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(login)
                        || u.getEmail().equalsIgnoreCase(login))
                .findFirst();
    }

    public Optional<User> findByUsername(String username) {
        return users.values().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }

    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(users.get(id));
    }
}
