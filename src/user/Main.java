package user;

public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();
        manager.addUser("Дамир Белялов", "damir.belyalov@example.com", "Admin");
        manager.addUser("Никита Пак", "nikita.pak@example.com", "User");

        System.out.println("Список пользователей после добавления:");
        manager.showUsers();

        manager.updateUser("nikita.pak@example.com", "Никита Пак", "Admin");
        System.out.println("\nСписок пользователей после обновления:");
        manager.showUsers();
        manager.removeUser("damir.belyalov@example.com");
        System.out.println("\nСписок пользователей после удаления:");
        manager.showUsers();
    }
}
