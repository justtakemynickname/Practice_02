import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println("Added: " + user);
    }

    public void removeUser(String email) {
        users.removeIf(u -> u.getEmail().equals(email));
        System.out.println("Removed user with email: " + email);
    }

    public void updateUser(String email, String newName, String newEmail, String newRole) {
        for (User u : users) {
            if (u.getEmail().equals(email)) {
                u.setName(newName);
                u.setEmail(newEmail);
                u.setRole(newRole);
                System.out.println("Updated: " + u);
                return;
            }
        }
        System.out.println("User with email " + email + " not found.");
    }

    public void listUsers() {
        System.out.println("=== Users List ===");
        for (User u : users) {
            System.out.println(u);
        }
    }
}
