package restaurant;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static AuthService authService;
    private static Restaurant restaurant;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        authService = new AuthService();

        restaurant = new Restaurant(
                "Restaurant Reservation System"
        );

        loadAllData();

        boolean running = true;

        while (running) {

            System.out.println("\n===== RESTAURANT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");

            System.out.print("Choose: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    User user = authService.login(
                            username, password
                    );

                    if (user == null) {

                        System.out.println("Invalid credentials!");

                    } else {

                        System.out.println(
                                "Welcome " + user.getFullName()
                        );

                        if (user.getRole() == Role.ADMIN) {

                            adminMenu(scanner);

                        } else {

                            clientMenu(scanner, user);
                        }
                    }

                    break;

                case "2":

                    System.out.print("Full Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Username: ");
                    String newUsername = scanner.nextLine();

                    System.out.print("Password: ");
                    String newPassword = scanner.nextLine();

                    if (authService.register(
                            name, newUsername, newPassword)) {

                        saveAllData();

                        System.out.println("Registration successful!");

                    } else {

                        System.out.println("Registration failed!");
                    }

                    break;

                case "3":

                    saveAllData();

                    running = false;

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }

    private static void loadAllData() {

        Object users = DataStorage.loadData("users.dat");

        if (users instanceof ArrayList<?>) {

            authService.setUsers((ArrayList<User>) users);
        }

        authService.createDefaultAdmin();

        Object tables = DataStorage.loadData("tables.dat");

        if (tables instanceof ArrayList<?>) {

            restaurant.setTables(
                    (ArrayList<RestaurantTable>) tables
            );
        }

        Object reservations =
                DataStorage.loadData("reservations.dat");

        if (reservations instanceof ArrayList<?>) {

            restaurant.getReservationManager().setReservations(
                    (ArrayList<Reservation>) reservations
            );
        }

        Object menu = DataStorage.loadData("menu.dat");

        if (menu instanceof Menu) {

            restaurant.setMenu((Menu) menu);
        }

        saveAllData();
    }

    private static void saveAllData() {

        DataStorage.saveData(
                authService.getUsers(),
                "users.dat"
        );

        DataStorage.saveData(
                restaurant.getTables(),
                "tables.dat"
        );

        DataStorage.saveData(
                restaurant.getReservationManager()
                        .getAllReservations(),
                "reservations.dat"
        );

        DataStorage.saveData(
                restaurant.getMenu(),
                "menu.dat"
        );
    }

    private static void clientMenu(
            Scanner scanner,
            User customer) {

        ReservationConsole console =
                new ReservationConsole(
                        scanner,
                        restaurant,
                        customer
                );

        boolean running = true;

        while (running) {

            System.out.println("\n===== CLIENT MENU =====");

            System.out.println("1. View Tables");
            System.out.println("2. View Menu");
            System.out.println("3. Create Reservation");
            System.out.println("4. My Reservations");
            System.out.println("5. Reschedule Reservation");
            System.out.println("6. Cancel Reservation");
            System.out.println("7. Logout");

            System.out.print("Choose: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    restaurant.displayTables();
                    break;

                case "2":
                    restaurant.getMenu().displayMenu();
                    break;

                case "3":
                    console.createReservation();
                    saveAllData();
                    break;

                case "4":
                    console.displayMyReservations();
                    break;

                case "5":
                    console.rescheduleReservation();
                    saveAllData();
                    break;

                case "6":
                    console.cancelReservation();
                    saveAllData();
                    break;

                case "7":
                    running = false;
                    saveAllData();
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private static void adminMenu(Scanner scanner) {

        boolean running = true;

        while (running) {

            System.out.println("\n===== ADMIN PANEL =====");

            System.out.println("1. View All Reservations");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. View All Users");
            System.out.println("4. Add Food");
            System.out.println("5. Add Drink");
            System.out.println("6. Add Table");
            System.out.println("7. View Tables");
            System.out.println("8. View Menu");
            System.out.println("9. Logout");

            System.out.print("Choose: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    restaurant.getReservationManager()
                            .displayAllReservations();

                    break;

                case "2":

                    System.out.print("Reservation ID: ");

                    int reservationId =
                            Integer.parseInt(scanner.nextLine());

                    restaurant.getReservationManager()
                            .adminCancelReservation(reservationId);

                    saveAllData();

                    break;

                case "3":

                    authService.displayUsers();

                    break;

                case "4":

                    System.out.print("Food name: ");
                    String foodName = scanner.nextLine();

                    System.out.print("Price: ");
                    double foodPrice =
                            Double.parseDouble(scanner.nextLine());

                    System.out.print("Category: ");
                    String category = scanner.nextLine();

                    int foodId =
                            restaurant.getMenu().getNextItemId();

                    restaurant.getMenu().addItem(
                            new Food(
                                    foodId,
                                    foodName,
                                    foodPrice,
                                    category
                            )
                    );

                    saveAllData();

                    System.out.println("Food added!");

                    break;

                case "5":

                    System.out.print("Drink name: ");
                    String drinkName = scanner.nextLine();

                    System.out.print("Price: ");
                    double drinkPrice =
                            Double.parseDouble(scanner.nextLine());

                    System.out.print("Size: ");
                    String size = scanner.nextLine();

                    int drinkId =
                            restaurant.getMenu().getNextItemId();

                    restaurant.getMenu().addItem(
                            new Drink(
                                    drinkId,
                                    drinkName,
                                    drinkPrice,
                                    size
                            )
                    );

                    saveAllData();

                    System.out.println("Drink added!");

                    break;

                case "6":

                    System.out.print("Table capacity: ");

                    int capacity =
                            Integer.parseInt(scanner.nextLine());

                    if (capacity > 0) {
                        restaurant.addTable(capacity);
                        saveAllData();
                    } else {
                        System.out.println("Invalid capacity!");
                    }

                    break;

                case "7":

                    restaurant.displayTables();

                    break;

                case "8":

                    restaurant.getMenu().displayMenu();

                    break;

                case "9":

                    running = false;

                    saveAllData();

                    System.out.println("Admin logged out!");

                    break;

                default:

                    System.out.println("Invalid option!");
            }
        }
    }
}