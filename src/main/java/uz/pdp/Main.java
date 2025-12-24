package uz.pdp;

import uz.pdp.entity.Post;
import uz.pdp.repository.FollowRepository;
import uz.pdp.repository.PostRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.service.AuthService;
import uz.pdp.service.FollowService;
import uz.pdp.service.PostService;
import uz.pdp.session.Session;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        UserRepository userRepo = new UserRepository();
        PostRepository postRepo = new PostRepository();
        FollowRepository followRepo = new FollowRepository();

        AuthService authService = new AuthService(userRepo);
        PostService postService = new PostService(postRepo);
        FollowService followService = new FollowService(followRepo, userRepo);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    -------------------------
                    1. Register
                    2. Login
                    3. Create Post
                    4. My Posts
                    5. Update Post
                    6. Delete Post
                    7. Follow User
                    8. My Followers
                    9. Logout
                    0. Exit
                    -------------------------
                    """);
            System.out.print("Tanlovingiz: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Noto‘g‘ri tanlov!");
                continue;
            }

            try {
                switch (choice) {

                    case 1 -> { // Register
                        System.out.print("Username: ");
                        String username = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Password: ");
                        String password = sc.nextLine();
                        authService.register(username, email, password);
                    }

                    case 2 -> { // Login
                        System.out.print("Username yoki Email: ");
                        String login = sc.nextLine();
                        System.out.print("Password: ");
                        String password = sc.nextLine();
                        authService.login(login, password);
                    }

                    case 3 -> { // Create Post
                        System.out.print("Post matni: ");
                        String content = sc.nextLine();
                        postService.createPost(content);
                    }

                    case 4 -> { // My Posts
                        List<Post> posts = postService.myPosts();
                        if (posts.isEmpty()) {
                            System.out.println("📭 Postlar mavjud emas");
                        } else {
                            System.out.println("📝 Mening postlarim:");
                            for (Post p : posts) {
                                System.out.println(p.getId() + " | " + p.getContent());
                            }
                        }
                    }

                    case 5 -> { // Update Post
                        System.out.print("Post ID: ");
                        UUID postId = UUID.fromString(sc.nextLine());
                        System.out.print("Yangi matn: ");
                        String newContent = sc.nextLine();
                        postService.updatePost(postId, newContent);
                    }

                    case 6 -> { // Delete Post
                        System.out.print("Post ID: ");
                        UUID postId = UUID.fromString(sc.nextLine());
                        postService.deletePost(postId);
                    }

                    case 7 -> { // Follow User
                        System.out.print("Follow qilinadigan username: ");
                        String username = sc.nextLine();
                        followService.followUser(username);
                    }

                    case 8 -> { // My Followers
                        followService.myFollowers();
                    }

                    case 9 -> { // Logout
                        Session.logout();
                    }

                    case 0 -> { // Exit
                        System.out.println("Dastur yopildi 👋");
                        System.exit(0);
                    }

                    default -> System.out.println("❌ Noto‘g‘ri tanlov!");
                }

            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }
}
