package restaurant;

import java.util.ArrayList;

public class AuthService {

    private ArrayList<User> users = new ArrayList<>();

    private int nextId = 1;

    public AuthService() {
    }

    public void createDefaultAdmin() {

        boolean adminExists = false;

        for (User user : users) {

            if (user.getRole() == Role.ADMIN) {
                adminExists = true;
                break;
            }
        }

        if (!adminExists) {

            users.add(new User(
                    nextId++,
                    "admin",
                    "admin123",
                    "Administrator",
                    Role.ADMIN
            ));
        }
    }

    public boolean register(String fullName,
                            String username,
                            String password) {

        if (fullName.isBlank()
                || username.isBlank()
                || password.isBlank()) {

            System.out.println("All fields are required!");
            return false;
        }

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists!");
                return false;
            }
        }

        User newUser = new User(
                nextId++,
                username,
                password,
                fullName,
                Role.CLIENT
        );

        users.add(newUser);

        return true;
    }

    public User login(String username, String password) {

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                return user;
            }
        }

        return null;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {

        this.users = users;

        int maxId = 0;

        for (User user : users) {
            maxId = Math.max(maxId, user.getId());
        }

        nextId = maxId + 1;
    }

    public void displayUsers() {

        System.out.println("\n--- REGISTERED USERS ---");

        for (User user : users) {

            System.out.println(
                    user.getId() + " | " +
                            user.getFullName() + " | " +
                            user.getUsername() + " | " +
                            user.getRole()
            );
        }
    }
}