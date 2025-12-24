package uz.pdp.session;

import uz.pdp.entity.User;

public class Session {

    private static User currentUser;

    // Foydalanuvchini sessiyaga qo‘yish
    public static void login(User user) {
        currentUser = user;
        System.out.println("✅ " + user.getUsername() + " login qilindi");
    }

    // Foydalanuvchini sessiyadan chiqarish
    public static void logout() {
        if (currentUser != null) {
            System.out.println("👋 " + currentUser.getUsername() + " logout bo‘ldi");
            currentUser = null;
        } else {
            System.out.println("❌ Hech kim login qilmagan");
        }
    }

    // Hozirgi foydalanuvchini olish
    public static User getCurrentUser() {
        if (currentUser == null) {
            throw new RuntimeException("❌ Iltimos, login qiling!");
        }
        return currentUser;
    }

    // Foydalanuvchi login qilgan yoki yo‘qligini tekshirish
    public static boolean isAuthenticated() {
        return currentUser != null;
    }
}
