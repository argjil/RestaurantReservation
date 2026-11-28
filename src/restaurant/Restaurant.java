
package restaurant;

import java.util.ArrayList;

public class Restaurant {

    private String name;

    private ArrayList<RestaurantTable> tables;

    private Menu menu;

    private ReservationManager reservationManager;

    // ================= CONSTRUCTOR =================

    public Restaurant(String name) {

        this.name = name;

        tables = new ArrayList<>();

        menu = new Menu();

        // Create default restaurant tables
        tables.add(new RestaurantTable(1, 2));
        tables.add(new RestaurantTable(2, 2));
        tables.add(new RestaurantTable(3, 4));
        tables.add(new RestaurantTable(4, 4));
        tables.add(new RestaurantTable(5, 6));

        // Create initial menu
        createDefaultMenu();

        // Initialize reservation manager
        reservationManager = new ReservationManager(tables);
    }

    // ================= DEFAULT MENU =================

    private void createDefaultMenu() {

        // Food
        menu.addItem(new Food(
                1,
                "Pizza",
                7.50,
                "Main Course"
        ));

        menu.addItem(new Food(
                2,
                "Burger",
                5.00,
                "Fast Food"
        ));

        menu.addItem(new Food(
                3,
                "Pasta",
                6.50,
                "Main Course"
        ));

        // Drinks
        menu.addItem(new Drink(
                4,
                "Coca Cola",
                2.00,
                "330ml"
        ));

        menu.addItem(new Drink(
                5,
                "Water",
                1.00,
                "500ml"
        ));

        menu.addItem(new Drink(
                6,
                "Juice",
                2.50,
                "250ml"
        ));
    }

    // ================= GETTERS =================

    public String getName() {
        return name;
    }

    public ArrayList<RestaurantTable> getTables() {
        return tables;
    }

    public Menu getMenu() {
        return menu;
    }

    public ReservationManager getReservationManager() {
        return reservationManager;
    }

    // ================= DISPLAY TABLES =================

    public void displayTables() {

        System.out.println("\n===== RESTAURANT TABLES =====");

        if (tables.isEmpty()) {
            System.out.println("No tables available.");
            return;
        }

        for (RestaurantTable table : tables) {
            table.displayTable();
        }
    }

    // ================= ADD TABLE =================

    public void addTable(int capacity) {

        if (capacity <= 0) {
            System.out.println("Invalid table capacity!");
            return;
        }

        int nextTableId = 1;

        for (RestaurantTable table : tables) {

            nextTableId = Math.max(
                    nextTableId,
                    table.getTableId() + 1
            );
        }

        RestaurantTable newTable =
                new RestaurantTable(nextTableId, capacity);

        tables.add(newTable);

        System.out.println("Table added successfully!");
    }

    // ================= SET TABLES =================

    public void setTables(ArrayList<RestaurantTable> tables) {

        this.tables = tables;

        // Update reservation manager with loaded tables
        this.reservationManager =
                new ReservationManager(this.tables);
    }

    // ================= SET MENU =================

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
