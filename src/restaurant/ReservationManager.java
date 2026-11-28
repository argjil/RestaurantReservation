
package restaurant;

import java.util.ArrayList;
import java.time.LocalDateTime;

public class ReservationManager {

    private ArrayList<Reservation> reservations;
    private ArrayList<RestaurantTable> tables;

    private int nextId;

    public ReservationManager(ArrayList<RestaurantTable> tables) {

        this.tables = tables;
        this.reservations = new ArrayList<>();
        this.nextId = 1;
    }

    // ================= TABLE AVAILABILITY =================

    public boolean isTableAvailable(
            RestaurantTable table,
            LocalDateTime start,
            LocalDateTime end,
            int excludedReservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.isCancelled()) {
                continue;
            }

            if (reservation.getReservationId()
                    == excludedReservationId) {
                continue;
            }

            if (reservation.getTable().getTableId()
                    == table.getTableId()) {

                LocalDateTime existingStart =
                        reservation.getStartTime();

                LocalDateTime existingEnd =
                        reservation.getEndTime();

                if (start.isBefore(existingEnd)
                        && end.isAfter(existingStart)) {

                    return false;
                }
            }
        }

        return true;
    }

    // ================= CREATE RESERVATION =================

    public Reservation createReservation(
            User customer,
            int tableId,
            int numberOfPeople,
            LocalDateTime start,
            LocalDateTime end) {

        if (start == null || end == null
                || !end.isAfter(start)
                || !start.isAfter(LocalDateTime.now())) {

            System.out.println("Invalid reservation time!");
            return null;
        }

        if (numberOfPeople <= 0) {
            System.out.println("Invalid number of people!");
            return null;
        }

        RestaurantTable selectedTable = null;

        for (RestaurantTable table : tables) {

            if (table.getTableId() == tableId) {
                selectedTable = table;
                break;
            }
        }

        if (selectedTable == null) {
            System.out.println("Table not found!");
            return null;
        }

        if (numberOfPeople > selectedTable.getCapacity()) {
            System.out.println("Table capacity is insufficient!");
            return null;
        }

        if (!isTableAvailable(
                selectedTable,
                start,
                end,
                -1)) {

            System.out.println("Table is already reserved!");
            return null;
        }

        Reservation reservation = new Reservation(
                nextId++,
                customer,
                selectedTable,
                start,
                end
        );

        reservations.add(reservation);

        System.out.println("Reservation created successfully!");

        return reservation;
    }

    // ================= GET CUSTOMER RESERVATIONS =================

    public ArrayList<Reservation> getReservations(User customer) {

        ArrayList<Reservation> customerReservations =
                new ArrayList<>();

        for (Reservation reservation : reservations) {

            if (reservation.getCustomer().getId()
                    == customer.getId()) {

                customerReservations.add(reservation);
            }
        }

        return customerReservations;
    }

    // ================= DISPLAY CUSTOMER RESERVATIONS =================

    public void displayReservations(User customer) {

        ArrayList<Reservation> customerReservations =
                getReservations(customer);

        if (customerReservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\n--- MY RESERVATIONS ---");

        for (Reservation reservation : customerReservations) {
            reservation.displayReservation();
        }
    }

    // ================= CANCEL CUSTOMER RESERVATION =================

    public boolean cancelReservation(
            int reservationId,
            User customer) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId() == reservationId
                    && reservation.getCustomer().getId()
                    == customer.getId()
                    && !reservation.isCancelled()) {

                reservation.cancelReservation();

                System.out.println("Reservation cancelled successfully!");

                return true;
            }
        }

        System.out.println("Reservation not found!");
        return false;
    }

    // ================= RESCHEDULE RESERVATION =================

    public boolean rescheduleReservation(
            int reservationId,
            User customer,
            LocalDateTime newStart,
            LocalDateTime newEnd) {

        if (newStart == null || newEnd == null
                || !newEnd.isAfter(newStart)
                || !newStart.isAfter(LocalDateTime.now())) {

            System.out.println("Invalid reservation time!");
            return false;
        }

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId() == reservationId
                    && reservation.getCustomer().getId()
                    == customer.getId()
                    && !reservation.isCancelled()) {

                if (!isTableAvailable(
                        reservation.getTable(),
                        newStart,
                        newEnd,
                        reservationId)) {

                    System.out.println(
                            "Table is not available at this time!"
                    );

                    return false;
                }

                reservation.setStartTime(newStart);
                reservation.setEndTime(newEnd);

                System.out.println(
                        "Reservation rescheduled successfully!"
                );

                return true;
            }
        }

        System.out.println("Reservation not found!");
        return false;
    }

    // ================= ADMIN: ALL RESERVATIONS =================

    public ArrayList<Reservation> getAllReservations() {
        return reservations;
    }

    public void displayAllReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\n--- ALL RESERVATIONS ---");

        for (Reservation reservation : reservations) {
            reservation.displayReservation();
        }
    }

    // ================= ADMIN: CANCEL RESERVATION =================

    public boolean adminCancelReservation(int reservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId() == reservationId
                    && !reservation.isCancelled()) {

                reservation.cancelReservation();

                System.out.println(
                        "Reservation cancelled by admin!"
                );

                return true;
            }
        }

        System.out.println("Reservation not found!");

        return false;
    }

    // ================= DATA STORAGE =================

    public void setReservations(
            ArrayList<Reservation> reservations) {

        this.reservations = reservations;

        int maxId = 0;

        for (Reservation reservation : reservations) {

            maxId = Math.max(
                    maxId,
                    reservation.getReservationId()
            );
        }

        nextId = maxId + 1;
    }
}
