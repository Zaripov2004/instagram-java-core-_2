package uz.pdp.service;

import uz.pdp.customexception.AuthException;
import uz.pdp.customexception.InvalidInputException;
import uz.pdp.customexception.UserAlreadyExistsException;
import uz.pdp.entity.User;
import uz.pdp.repository.UserRepository;
import uz.pdp.session.Session;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register
    public void register(String username, String email, String password) {

        // 1️⃣ Validation
        if (username == null || username.length() < 3) {
            throw new InvalidInputException("Username kamida 3 ta belgidan iborat bo‘lsin");
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("Email noto‘g‘ri");
        }

        if (password == null || password.length() < 6) {
            throw new InvalidInputException("Password kamida 6 ta belgidan iborat bo‘lsin");
        }

        // 2️⃣ Uniqueness
        if (userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException("Bunday username mavjud");
        }

        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("Bunday email mavjud");
        }

        // 3️⃣ Hash password
        String hashedPassword = hashPassword(password);

        // 4️⃣ Create & save
        User user = new User(username, email, hashedPassword);
        userRepository.save(user);

        System.out.println("✅ Registration muvaffaqiyatli: " + username);
    }

    // Login
    public User login(String login, String password) {

        User user = userRepository.findByUsernameOrEmail(login)
                .orElseThrow(() -> new AuthException("User topilmadi"));

        String hashedInput = hashPassword(password);

        if (!user.getPassword().equals(hashedInput)) {
            throw new AuthException("Password noto‘g‘ri");
        }

        Session.login(user);
        System.out.println("✅ Login muvaffaqiyatli: " + user.getUsername());
        return user;
    }

    // Password hashing
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash error", e);
        }
    }
}
