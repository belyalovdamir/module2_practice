package user;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users = new ArrayList<>();
    public void addUser(String name, String email, String role) {
        users.add(new User(name, email, role));
    }
    public void removeUser(String email) {
        users.removeIf(u -> u.email.equals(email));
    }
    public void updateUser(String email, String newName, String newRole) {
        for (User u : users) {
            if (u.email.equals(email)) {
                u.name = newName;
                u.role = newRole;
                break;
            }
        }
    }
    public void showUsers() {
        for (User u : users) {
            System.out.println("Имя: " + u.name + ", Email: " + u.email + ", Роль: " + u.role);
        }
    }
}
