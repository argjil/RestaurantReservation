package restaurant;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ReservationConsole {

    private Scanner scanner;
    private Restaurant restaurant;
    private User customer;

    private DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public ReservationConsole(
            Scanner scanner,
            Restaurant restaurant,
            User customer) {

        this.scanner = scanner;
        this.restaurant = restaurant;
        this.customer = customer;
    }

    public void createReservation() {

        System.out.println("\n===== CREATE RESERVATION =====");

        restaurant.displayTables();

        System.out.print("\nChoose table ID: ");
        int tableId = Integer.parseInt(scanner.nextLine());

        System.out.print("Number of people: ");
        int people = Integer.parseInt(scanner.nextLine());

        System.out.println("Date format: yyyy-MM-dd HH:mm");

        System.out.print("Reservation date and time: ");

        String dateInput = scanner.nextLine();

        LocalDateTime start;

        try {
            start = LocalDateTime.parse(dateInput, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format!");
            return;
        }

        System.out.print("Duration in hours: ");

        int duration = Integer.parseInt(scanner.nextLine());

        if (duration <= 0) {
            System.out.println("Invalid duration!");
            return;
        }

        LocalDateTime end = start.plusHours(duration);

        Reservation reservation =
                restaurant.getReservationManager().createReservation(
                        customer,
                        tableId,
                        people,
                        start,
                        end
                );

        if (reservation != null) {

            System.out.println("\nWould you like to order food or drinks?");

            addItemsToOrder(reservation);
        }
    }

    private void addItemsToOrder(Reservation reservation) {

        boolean ordering = true;

        while (ordering) {

            restaurant.getMenu().displayMenu();

            System.out.println("\nEnter product ID to add.");
            System.out.println("Enter 0 to finish your order.");

            System.out.print("Product ID: ");

            int itemId = Integer.parseInt(scanner.nextLine());

            if (itemId == 0) {
                ordering = false;
                break;
            }

            MenuItem item = restaurant.getMenu().findItem(itemId);

            if (item != null) {
                reservation.getOrder().addItem(item);
            } else {
                System.out.println("Product not found!");
            }
        }

        reservation.getOrder().displayOrder();
    }

    public void displayMyReservations() {

        restaurant.getReservationManager()
                .displayReservations(customer);
    }

    public void cancelReservation() {

        System.out.print("Enter Reservation ID to cancel: ");

        int id = Integer.parseInt(scanner.nextLine());

        restaurant.getReservationManager()
                .cancelReservation(id, customer);
    }

    public void rescheduleReservation() {

        System.out.print("Enter Reservation ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        System.out.println("New date format: yyyy-MM-dd HH:mm");

        System.out.print("New date and time: ");

        String dateInput = scanner.nextLine();

        LocalDateTime newStart;

        try {
            newStart = LocalDateTime.parse(dateInput, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format!");
            return;
        }

        System.out.print("New duration in hours: ");

        int duration = Integer.parseInt(scanner.nextLine());

        if (duration <= 0) {
            System.out.println("Invalid duration!");
            return;
        }

        LocalDateTime newEnd = newStart.plusHours(duration);

        restaurant.getReservationManager()
                .rescheduleReservation(
                        id,
                        customer,
                        newStart,
                        newEnd
                );
    }
}