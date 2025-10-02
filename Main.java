public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        User u1 = new User("Ivan", "ivan@example.com", "Admin");
        User u2 = new User("Anna", "anna@example.com", "User");

        manager.addUser(u1);
        manager.addUser(u2);

        manager.listUsers();

        manager.updateUser("ivan@example.com", "Ivan Petrov", "ivan.petrov@example.com", "Admin");

        manager.listUsers();

        manager.removeUser("anna@example.com");

        manager.listUsers();
    }
}
